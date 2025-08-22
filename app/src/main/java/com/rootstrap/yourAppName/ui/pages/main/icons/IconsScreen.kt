package com.rootstrap.yourAppName.ui.pages.main.icons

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
import com.rootstrap.yourAppName.ui.common.ImageGridItem
import com.rootstrap.yourAppName.ui.common.ImageGridView
import com.rootstrap.yourAppName.ui.theme.AppTheme

@Composable
fun IconsScreen(paddingValues: PaddingValues = PaddingValues()) {
    var selectedIcon by remember { mutableStateOf<ImageGridItem?>(null) }
    var showOverlay by remember { mutableStateOf(false) }

    val icons =
            listOf(
                    ImageGridItem.fromLocalResource(
                            id = 1,
                            title = "Title",
                            imageRes = R.drawable.sample_icon_banner,
                    ),
                    ImageGridItem.fromLocalResource(
                            id = 2,
                            title = "Title",
                            imageRes = R.drawable.sample_icon_banner,
                    ),
                    ImageGridItem.fromLocalResource(
                            id = 3,
                            title = "Title",
                            imageRes = R.drawable.sample_icon_banner,
                    ),
                    ImageGridItem.fromLocalResource(
                            id = 4,
                            title = "Title",
                            imageRes = R.drawable.sample_icon_banner,
                    ),
                    ImageGridItem.fromLocalResource(
                            id = 5,
                            title = "Title",
                            imageRes = R.drawable.sample_icon_banner,
                    ),
                    ImageGridItem.fromLocalResource(
                            id = 6,
                            title = "Title",
                            imageRes = R.drawable.sample_icon_banner,
                    ),
            )

    Column(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
        ImageGridView(
                icons,
                1,
                onItemClick = {
                    selectedIcon = it
                    showOverlay = true
                }
        )
    }

    // Show overlay when a icon is selected
    if (showOverlay && selectedIcon != null) {
        IconsOverlay(
                icon = selectedIcon!!,
                onClose = {
                    showOverlay = false
                    selectedIcon = null
                }
        )
    }
}

@Preview(showSystemUi = true)
@Composable
private fun IconsScreenPreview() {
    AppTheme { IconsScreen(paddingValues = PaddingValues(bottom = 80.dp)) }
}
