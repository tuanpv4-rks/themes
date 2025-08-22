package com.rootstrap.yourAppName.utils

import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.core.content.pm.ShortcutInfoCompat
import androidx.core.content.pm.ShortcutManagerCompat
import androidx.core.graphics.drawable.IconCompat
import com.rootstrap.yourAppName.ui.pages.main.icons.ShortcutProxyActivity

fun requestPinShortcut(
        context: Context,
        shortLabel: String,
        icon: Int,
        packageName: String,
): Boolean {
    if (ShortcutManagerCompat.isRequestPinShortcutSupported(context)) {
        val launchIntent = context.packageManager.getLaunchIntentForPackage(packageName)
        if (launchIntent == null) {
            Toast.makeText(context, "$shortLabel is not installed.", Toast.LENGTH_SHORT).show()
            return false
        }

        val proxyIntent = Intent(context, ShortcutProxyActivity::class.java).apply {
            action = Intent.ACTION_VIEW
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            putExtra(ShortcutProxyActivity.EXTRA_TARGET_PACKAGE, packageName)
        }

        val shortcutId = "shortcut-$packageName"

        val shortcutInfo = ShortcutInfoCompat.Builder(context, shortcutId)
                .setShortLabel(shortLabel)
                .setIcon(IconCompat.createWithResource(context, icon))
                .setIntent(proxyIntent)
                .build()

        ShortcutManagerCompat.requestPinShortcut(
                context,
                shortcutInfo,
                null,
        )
        return true
    } else {
        Toast.makeText(context, "Pinned shortcuts are not supported on this device.", Toast.LENGTH_SHORT).show()
        return false
    }
}
