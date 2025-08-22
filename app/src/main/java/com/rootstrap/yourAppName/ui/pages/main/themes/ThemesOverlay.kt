package com.rootstrap.yourAppName.ui.pages.main.themes

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.rootstrap.R
import com.rootstrap.yourAppName.ui.common.ImageGridItem
import com.rootstrap.yourAppName.ui.theme.AppTheme
import com.rootstrap.yourAppName.ui.theme.ShapeRadius
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import com.rootstrap.yourAppName.ui.pages.main.icons.ShortcutTargets
import com.rootstrap.yourAppName.utils.requestPinShortcut
import com.rootstrap.yourAppName.utils.applyWallpaper
import com.rootstrap.yourAppName.utils.addWidgetToHomeScreen

@Composable
fun ThemesOverlay(theme: ImageGridItem, onClose: () -> Unit) {
    var selectedTabIndex by remember { mutableStateOf(0) }
    val tabs = listOf("Wallpaper", "Icons", "Widget")
    val context = LocalContext.current
    
    Dialog(
        onDismissRequest = onClose,
        properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = true,
            usePlatformDefaultWidth = false
        )
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Tab Row
            TabRow(
                selectedTabIndex = selectedTabIndex,
                modifier = Modifier.fillMaxWidth()
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTabIndex == index,
                        onClick = { selectedTabIndex = index },
                        text = { Text(title) }
                    )
                }
            }
            
            // Tab Content
            when (selectedTabIndex) {
                0 -> {
                    // Wallpaper tab - show sample_wallpaper
                    Column(
                        modifier = Modifier.fillMaxWidth().weight(1f)
                    ) {
                        Image(
                            painter = painterResource(R.drawable.sample_wallpaper),
                            contentDescription = "Sample Wallpaper",
                            modifier = Modifier.fillMaxWidth().weight(1f),
                            contentScale = ContentScale.Fit
                        )
                        
                        // Wallpaper tab buttons
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = onClose,
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(ShapeRadius.small),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                                )
                            ) {
                                Text(
                                    text = "Close",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Button(
                                onClick = {
                                    applyWallpaper(context, R.drawable.sample_wallpaper) { success ->
                                        if (success) onClose()
                                    }
                                },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(ShapeRadius.small),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary
                                )
                            ) {
                                Text(
                                    text = "Apply",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onPrimary
                                )
                            }
                        }
                    }
                }
                1 -> {
                    // Icons tab - show all icon images with clickable functionality
                    Column(
                        modifier = Modifier.fillMaxWidth().weight(1f)
                    ) {
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(4),
                            modifier = Modifier.fillMaxWidth().weight(1f),
                            verticalArrangement = Arrangement.spacedBy(32.dp),
                            horizontalArrangement = Arrangement.spacedBy(32.dp)
                        ) {
                            val iconList = ShortcutTargets.all
                            
                            items(iconList) { icon ->
                                Image(
                                    painter = painterResource(icon.image),
                                    contentDescription = icon.title,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .aspectRatio(1f)
                                        .clickable {
                                            val initiated = requestPinShortcut(
                                                context = context,
                                                shortLabel = icon.title,
                                                icon = icon.image,
                                                packageName = icon.packageName
                                            )
                                            if (initiated) {
                                                onClose()
                                            }
                                        },
                                    contentScale = ContentScale.Fit
                                )
                            }
                        }
                        
                        // Icons tab - only close button
                        Button(
                            onClick = onClose,
                            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                            shape = RoundedCornerShape(ShapeRadius.small),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.surfaceVariant
                            )
                        ) {
                            Text(
                                text = "Close",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                2 -> {
                    // Widget tab - show sample_widget
                    Column(
                        modifier = Modifier.fillMaxWidth().weight(1f)
                    ) {
                        Image(
                            painter = painterResource(R.drawable.sample_widget),
                            contentDescription = "Sample Widget",
                            modifier = Modifier.fillMaxWidth().weight(1f),
                            contentScale = ContentScale.Fit
                        )
                        
                        // Widget tab buttons
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = onClose,
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(ShapeRadius.small),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                                )
                            ) {
                                Text(
                                    text = "Close",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Button(
                                onClick = { 
                                    addWidgetToHomeScreen(context) { success ->
                                        if (success) onClose()
                                    }
                                },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(ShapeRadius.small),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary
                                )
                            ) {
                                Text(
                                    text = "Apply",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onPrimary
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun ThemesOverlayPreview() {
    AppTheme {
        ThemesOverlay(
                    theme = ImageGridItem.fromLocalResource(
            id = 1,
            title = "Sample Theme",
            imageRes = R.drawable.sample_theme
        ),
            onClose = {}
        )
    }
}


