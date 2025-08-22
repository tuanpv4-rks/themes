package com.rootstrap.yourAppName.ui.pages.main.wallpapers

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rootstrap.yourAppName.data.service.RemoteConfigService
import com.rootstrap.yourAppName.ui.common.ImageGridItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class WallpapersViewModel : ViewModel() {
    private val remoteConfigService = RemoteConfigService()

    private val _uiState = MutableStateFlow(WallpapersUiState())
    val uiState: StateFlow<WallpapersUiState> = _uiState.asStateFlow()

    init {
        loadWallpapers()
    }

    private fun loadWallpapers() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            remoteConfigService.fetchWallpapers()
                .onSuccess { list ->
                    val storageUrl = remoteConfigService.getStorageUrl()
                    val items = list.map { w ->
                        ImageGridItem.fromRemoteUrl(
                            id = w.id.toString(),
                            title = w.name,
                            imageUrl = "$storageUrl${w.thumbnails}"
                        )
                    }
                    _uiState.value = _uiState.value.copy(
                        wallpapers = items,
                        isLoading = false,
                        error = null
                    )
                }
                .onFailure {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = "Something went wrong"
                    )
                }
        }
    }
}

data class WallpapersUiState(
    val wallpapers: List<ImageGridItem> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)


