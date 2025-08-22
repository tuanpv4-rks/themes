package com.rootstrap.yourAppName.ui.pages.main.icons

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast

class ShortcutProxyActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val targetPackage = intent.getStringExtra(EXTRA_TARGET_PACKAGE)
        if (targetPackage.isNullOrBlank()) {
            finish()
            return
        }

        try {
            val launchIntent = packageManager.getLaunchIntentForPackage(targetPackage)
            if (launchIntent == null) {
                Toast.makeText(applicationContext, "App is not installed.", Toast.LENGTH_SHORT).show()
                finish()
                return
            }

            launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(launchIntent)
        } catch (t: Throwable) {
            Log.e(TAG, "Failed to launch target app: $targetPackage", t)
            Toast.makeText(applicationContext, "Unable to open app.", Toast.LENGTH_SHORT).show()
        } finally {
            finish()
        }
    }

    companion object {
        private const val TAG = "ShortcutProxyActivity"
        const val EXTRA_TARGET_PACKAGE = "extra_target_package"
    }
}


