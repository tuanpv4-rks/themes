package com.rootstrap.yourAppName.ui.pages.main.home.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DismissDirection
import androidx.compose.material3.DismissValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.SwipeToDismiss
import androidx.compose.material3.rememberDismissState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rootstrap.yourAppName.ui.theme.AppColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun <T> SwipeToDismissItem(
    item: T,
    onDismiss: (T) -> Unit,
    content: @Composable (T) -> Unit // ✅ Dynamic UI
) {
    val dismissState = rememberDismissState(
        confirmValueChange = { dismissValue ->
            if (dismissValue == DismissValue.DismissedToStart || dismissValue == DismissValue.DismissedToEnd) {
                onDismiss(item) // ✅ Call remove function
                true
            } else false
        }
    )

    AnimatedVisibility(
        visible = //dismissState.dismissDirection != DismissDirection.StartToEnd &&
                dismissState.dismissDirection != DismissDirection.EndToStart,
        exit = fadeOut() + shrinkVertically()
    ) {
        SwipeToDismiss(
            state = dismissState,
            background = {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .background(AppColor.red),
                    shape = RoundedCornerShape(8.dp),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete", tint = AppColor.white)
                }
            },
            dismissContent = {
                content(item)
            }
        )
    }
}
