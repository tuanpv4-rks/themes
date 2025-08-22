package com.rootstrap.yourAppName.ui.common

data class ImageGridItem(
    val id: String,
    val title: String,
    val imageUrl: String? = null,
    val localImageRes: Int? = null
) {
    companion object {
        fun fromLocalResource(id: Int, title: String, imageRes: Int): ImageGridItem {
            return ImageGridItem(
                id = id.toString(),
                title = title,
                localImageRes = imageRes
            )
        }

        fun fromRemoteUrl(id: String, title: String, imageUrl: String): ImageGridItem {
            return ImageGridItem(
                id = id,
                title = title,
                imageUrl = imageUrl
            )
        }
    }
}

