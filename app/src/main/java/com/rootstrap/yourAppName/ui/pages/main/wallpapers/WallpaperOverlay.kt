package com.rootstrap.yourAppName.ui.pages.main.wallpapers

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import com.rootstrap.R
import com.rootstrap.yourAppName.ui.common.ImageGridItem
import com.rootstrap.yourAppName.ui.theme.AppTheme
import com.rootstrap.yourAppName.ui.theme.ShapeRadius
import com.rootstrap.yourAppName.utils.applyWallpaper

@Composable
fun WallpaperOverlay(wallpaper: ImageGridItem, onClose: () -> Unit) {
    val context = LocalContext.current
    Dialog(
            onDismissRequest = onClose,
            properties =
                    DialogProperties(
                            dismissOnBackPress = true,
                            dismissOnClickOutside = true,
                            usePlatformDefaultWidth = false
                    )
    ) {
        Column(
                modifier = Modifier.fillMaxSize().padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Wallpaper image - expands to fill remaining height
            if (wallpaper.imageUrl != null) {
                AsyncImage(
                    model = wallpaper.imageUrl,
                    contentDescription = wallpaper.title,
                    modifier = Modifier.fillMaxWidth().weight(1f), // fills available vertical space
                    contentScale = ContentScale.Fit
                )
            } else if (wallpaper.localImageRes != null) {
                Image(
                    painter = painterResource(wallpaper.localImageRes),
                    contentDescription = wallpaper.title,
                    modifier = Modifier.fillMaxWidth().weight(1f), // fills available vertical space
                    contentScale = ContentScale.Fit
                )
            }

            // Footer with two buttons (50% / 50%)
            Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                        onClick = onClose,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(ShapeRadius.small),
                        colors =
                                ButtonDefaults.buttonColors(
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
                            wallpaper.localImageRes?.let { imageRes ->
                                applyWallpaper(context, imageRes) { success ->
                                    if (success) onClose()
                                }
                            }
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(ShapeRadius.small),
                        colors =
                                ButtonDefaults.buttonColors(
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

@Preview(showSystemUi = true)
@Composable
private fun WallpaperOverlayPreview() {
    AppTheme {
        WallpaperOverlay(
                wallpaper =
                        ImageGridItem.fromLocalResource(
                                id = 1,
                                title = "Sample Wallpaper",
                                imageRes = R.drawable.sample_wallpaper
                        ),
                onClose = {}
        )
    }
}
