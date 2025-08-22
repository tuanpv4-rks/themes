package com.rootstrap.yourAppName.ui.pages.main.icons

import com.rootstrap.R

data class ShortcutTarget(
        val id: Int,
        val title: String,
        val image: Int,
        val packageName: String,
)

object ShortcutTargets {
    val all: List<ShortcutTarget> = listOf(
            ShortcutTarget(
                    id = 1,
                    title = "Chrome",
                    image = R.drawable.chrome_icon,
                    packageName = "com.android.chrome",
            ),
            ShortcutTarget(
                    id = 2,
                    title = "Youtube",
                    image = R.drawable.youtube_icon,
                    packageName = "com.google.android.youtube",
            ),
            ShortcutTarget(
                    id = 3,
                    title = "Instagram",
                    image = R.drawable.instagram_icon,
                    packageName = "com.instagram.android",
            ),
            ShortcutTarget(
                    id = 4,
                    title = "Zalo",
                    image = R.drawable.zalo_icon,
                    packageName = "com.zing.zalo",
            ),
    )
}


