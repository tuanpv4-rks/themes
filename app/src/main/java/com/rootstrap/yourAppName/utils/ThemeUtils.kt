package com.rootstrap.yourAppName.utils

import android.app.WallpaperManager
import android.graphics.BitmapFactory
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Build
import android.app.PendingIntent
import android.widget.Toast
import com.rootstrap.yourAppName.ui.pages.main.widgets.SimpleWidgetProvider

/**
 * Applies a wallpaper to the device using the provided drawable resource
 * @param context The application context
 * @param drawableResId The drawable resource ID of the wallpaper
 * @param onResult Callback with success/failure result
 */
fun applyWallpaper(context: Context, drawableResId: Int, onResult: (Boolean) -> Unit) {
    try {
        val wallpaperManager = WallpaperManager.getInstance(context)

        // Decode drawable resource to bitmap
        val bitmap = BitmapFactory.decodeResource(
            context.resources,
            drawableResId
        )

        // Set bitmap as wallpaper
        wallpaperManager.setBitmap(bitmap)
        
        Toast.makeText(context, "Wallpaper applied successfully!", Toast.LENGTH_SHORT).show()
        onResult(true)
    } catch (e: Exception) {
        e.printStackTrace()
        Toast.makeText(context, "Failed to apply wallpaper", Toast.LENGTH_SHORT).show()
        onResult(false)
    }
}

/**
 * Adds a widget to the home screen
 * @param context The application context
 * @param onResult Callback with success/failure result
 */
fun addWidgetToHomeScreen(context: Context, onResult: (Boolean) -> Unit) {
    val appWidgetManager = AppWidgetManager.getInstance(context)
    val componentName = ComponentName(context, SimpleWidgetProvider::class.java)
    
    // Check if the widget is available
    if (appWidgetManager.isRequestPinAppWidgetSupported) {
        // Request to pin the widget
        val successCallback = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            PendingIntent.getBroadcast(
                context, 0, Intent(),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
        } else {
            null
        }

        appWidgetManager.requestPinAppWidget(componentName, null, successCallback)
        Toast.makeText(context, "Widget added successfully!", Toast.LENGTH_SHORT).show()
        onResult(true)
    } else {
        // Fallback: Show toast or open widget picker
        Toast.makeText(context, "Widget pinning not supported", Toast.LENGTH_SHORT).show()
        
        // Alternative: Open widget configuration
        val intent = Intent(AppWidgetManager.ACTION_APPWIDGET_CONFIGURE)
        intent.component = componentName
        context.startActivity(intent)
        onResult(false)
    }
}
