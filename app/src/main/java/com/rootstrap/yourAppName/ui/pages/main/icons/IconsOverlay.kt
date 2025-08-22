package com.rootstrap.yourAppName.ui.pages.main.icons

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import com.rootstrap.R
import com.rootstrap.yourAppName.ui.common.ImageGridItem
import com.rootstrap.yourAppName.ui.theme.AppTheme
import com.rootstrap.yourAppName.ui.theme.ShapeRadius
import com.rootstrap.yourAppName.utils.requestPinShortcut

@Suppress("UNUSED_PARAMETER")
@Composable
fun IconsOverlay(icon: ImageGridItem, onClose: () -> Unit) {
    val context = LocalContext.current
    val icons = ShortcutTargets.all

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
            LazyVerticalGrid(
                    columns = GridCells.Fixed(4),
                    modifier = Modifier.fillMaxSize().weight(1f),
                    verticalArrangement = Arrangement.spacedBy(32.dp),
                    horizontalArrangement = Arrangement.spacedBy(32.dp)
            ) {
                items(icons) { gridIcon ->
                    Image(
                            painter = painterResource(gridIcon.image),
                            contentDescription = gridIcon.title,
                            modifier =
                                    Modifier.fillMaxWidth().aspectRatio(1f).clickable {
                                        val initiated = requestPinShortcut(
                                                context = context,
                                                shortLabel = gridIcon.title,
                                                icon = gridIcon.image,
                                                packageName = gridIcon.packageName
                                        )
                                        if (initiated) onClose()
                                    },
                            contentScale = ContentScale.Fit
                    )
                }
            }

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
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun IconsOverlayPreview() {
    AppTheme {
        IconsOverlay(
                icon =
                        ImageGridItem.fromLocalResource(
                                id = 1,
                                title = "Sample Icon",
                                imageRes = R.drawable.sample_icon_banner
                        ),
                onClose = {}
        )
    }
}
