package com.rootstrap.yourAppName.ui.pages.main.widgets

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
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
import androidx.compose.ui.platform.LocalContext
import com.rootstrap.yourAppName.utils.addWidgetToHomeScreen

@Composable
fun WidgetsOverlay(widget: ImageGridItem, onClose: () -> Unit) {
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
            if (widget.imageUrl != null) {
                AsyncImage(
                    model = widget.imageUrl,
                    contentDescription = widget.title,
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    contentScale = ContentScale.Fit
                )
            } else if (widget.localImageRes != null) {
                Image(
                    painter = painterResource(widget.localImageRes),
                    contentDescription = widget.title,
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    contentScale = ContentScale.Fit
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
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

@Preview(showSystemUi = true)
@Composable
private fun WidgetsOverlayPreview() {
    AppTheme {
        WidgetsOverlay(
                    widget = ImageGridItem.fromLocalResource(
            id = 1,
            title = "Sample Widget",
            imageRes = R.drawable.sample_widget
        ),
            onClose = {}
        )
    }
}


