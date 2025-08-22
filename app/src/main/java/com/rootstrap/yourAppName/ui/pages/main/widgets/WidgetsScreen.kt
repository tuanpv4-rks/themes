package com.rootstrap.yourAppName.ui.pages.main.widgets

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
fun WidgetsScreen(
    paddingValues: PaddingValues = PaddingValues()
) { 
    var selectedWidget by remember { mutableStateOf<ImageGridItem?>(null) }
    var showOverlay by remember { mutableStateOf(false) }
    
    // TODO: replace image with the correct thumbnails url
    val widgets = listOf(
        ImageGridItem.fromLocalResource(
            id = 1,
            title = "Title",
            imageRes = R.drawable.sample_widget,
        ),
        ImageGridItem.fromLocalResource(
            id = 1,
            title = "Title",
            imageRes = R.drawable.sample_widget,
        ),
        ImageGridItem.fromLocalResource(
            id = 1,
            title = "Title",
            imageRes = R.drawable.sample_widget,
        ),
        ImageGridItem.fromLocalResource(
            id = 1,
            title = "Title",
            imageRes = R.drawable.sample_widget, 
        ),
        ImageGridItem.fromLocalResource(
            id = 1,
            title = "Title",
            imageRes = R.drawable.sample_widget,
        ),
        ImageGridItem.fromLocalResource(
            id = 1,
            title = "Title",
            imageRes = R.drawable.sample_widget,
        ),   
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
    ) {
        ImageGridView(
            items = widgets,
            columns = 1,
            onItemClick = { widget ->
                selectedWidget = widget
                showOverlay = true
            }
        )
    }

    if (showOverlay && selectedWidget != null) {
        WidgetsOverlay(
            widget = selectedWidget!!,
            onClose = {
                showOverlay = false
                selectedWidget = null
            }
        )
    }
}

@Preview(showSystemUi = true)
@Composable
private fun WidgetsScreenPreview() {
    AppTheme { 
        WidgetsScreen(
            paddingValues = PaddingValues(bottom = 80.dp)
        ) 
    }
}
