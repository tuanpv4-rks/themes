package com.rootstrap.yourAppName.ui.pages.main.control

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage
import com.rootstrap.R
import com.rootstrap.yourAppName.ui.common.ImageGridItem
import com.rootstrap.yourAppName.ui.theme.AppTheme

@Composable
fun ControlScreen(
    paddingValues: PaddingValues = PaddingValues(),
    viewModel: ControlViewModel = viewModel()
) {
    var selectedControl by remember { mutableStateOf<ImageGridItem?>(null) }
    
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
    ) {
        when {
            uiState.isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Loading...")
                }
            }
            uiState.error != null -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Something went wrong",
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
            else -> {
                // Simple grid for controls with URL images
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(8.dp),
                    verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp),
                    horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)
                ) {
                    items(uiState.controls) { control ->
                        if (control.imageUrl != null) {
                            AsyncImage(
                                model = control.imageUrl,
                                contentDescription = control.title,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clickable(
                                        interactionSource = MutableInteractionSource(),
                                        indication = null
                                    ) { 
                                        selectedControl = control
                                    },
                                contentScale = ContentScale.FillWidth,
                            )
                        }
                    }
                }
            }
        }
    }

    // Show overlay when selectedControl is not null
    selectedControl?.let { control ->
        ControlOverlay(
            control = control,
            onClose = {
                selectedControl = null
            }
        )
    }
}

@Preview(showSystemUi = true)
@Composable
private fun ControlScreenPreview() {
    AppTheme {
        ControlScreen(
            paddingValues = PaddingValues(bottom = 80.dp)
        )
    }
}
