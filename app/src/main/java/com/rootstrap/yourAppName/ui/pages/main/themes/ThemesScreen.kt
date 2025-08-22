package com.rootstrap.yourAppName.ui.pages.main.themes

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rootstrap.R
import com.rootstrap.yourAppName.ui.common.CategoryButtons
import com.rootstrap.yourAppName.ui.common.ImageGridItem
import com.rootstrap.yourAppName.ui.common.ImageGridView
import com.rootstrap.yourAppName.ui.theme.AppTheme

@Composable
fun ThemesScreen(
    paddingValues: PaddingValues = PaddingValues()
) {
    var selectedTheme by remember { mutableStateOf<ImageGridItem?>(null) }
    var showOverlay by remember { mutableStateOf(false) }
    val categories =
        listOf(
            "New🔥",
            "Holiday☃️",
            "Anime🌸",
            "Kpop🎶",
            "Aesthetic🌈",
            "Cute🦄",
            "Sanrio🎀",
            "Neon🌠",
            "Blue💎",
            "Green🍀",
            "Halloween🎃",
            "Love💗",
            "Purple🔮",
            "Spring🌷",
            "Dark🖤",
            "Light🌟",
            "Art🎨",
            "Red🩸"
        )

    // TODO: replace image with the correct thumbnails url
    val themes = listOf(
        ImageGridItem.fromLocalResource(
            id = 1,
            title = "Title",
            imageRes = R.drawable.sample_theme,
        ),
        ImageGridItem.fromLocalResource(
            id = 1,
            title = "Title",
            imageRes = R.drawable.sample_theme,
        ),
        ImageGridItem.fromLocalResource(
            id = 1,
            title = "Title",
            imageRes = R.drawable.sample_theme,
        ),
        ImageGridItem.fromLocalResource(
            id = 1,
            title = "Title",
            imageRes = R.drawable.sample_theme,
        ),
        ImageGridItem.fromLocalResource(
            id = 1,
            title = "Title",
            imageRes = R.drawable.sample_theme,
        ),
        ImageGridItem.fromLocalResource(
            id = 1,
            title = "Title",
            imageRes = R.drawable.sample_theme,
        ),
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
    ) {
        // Horizontal scrollable list of theme category buttons
        CategoryButtons(
            items = categories,
            onItemClick = { category -> /* Handle category selection */ }
        )

        ImageGridView(
            items = themes,
            onItemClick = { theme ->
                selectedTheme = theme
                showOverlay = true
            }
        )
    }

    if (showOverlay && selectedTheme != null) {
        ThemesOverlay(
            theme = selectedTheme!!,
            onClose = {
                showOverlay = false
                selectedTheme = null
            }
        )
    }
}

@Preview(showSystemUi = true)
@Composable
private fun ThemesScreenPreview() {
    AppTheme { 
        ThemesScreen(
            paddingValues = PaddingValues(bottom = 80.dp) // Simulate bottom nav height
        ) 
    }
}
