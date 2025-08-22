package com.rootstrap.yourAppName.ui.common

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems

@Composable
fun <T : Any> AppPaging(
    items: LazyPagingItems<T>,
    itemContent: @Composable (T) -> Unit
) {
    LazyColumn {
        items(items.itemCount) { index ->
            items[index]?.let { item ->
                itemContent(item)
            }
        }

        // Loading & Error States
        items.apply {
            when {
                loadState.refresh is LoadState.Loading -> {
                    item { LoadingIndicator() }
                }
                loadState.append is LoadState.Loading -> {
                    item { LoadingIndicator() }
                }
                loadState.append is LoadState.Error -> {
                    val error = (loadState.append as LoadState.Error).error
//                    item { ErrorMessage(error.message ?: "Unknown error") }
                }
            }
        }
    }
}

@Composable
fun LoadingIndicator() {
    Box(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}