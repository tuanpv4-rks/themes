package com.rootstrap.yourAppName.models

import androidx.annotation.DrawableRes

data class CustomAppIcon(
    val id: String,
    val appName: String,
    val packageName: String,
    @DrawableRes val iconResId: Int,
    val description: String = ""
)
