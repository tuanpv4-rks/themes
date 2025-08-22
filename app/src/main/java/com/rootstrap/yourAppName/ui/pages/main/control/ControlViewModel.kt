package com.rootstrap.yourAppName.ui.pages.main.control

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rootstrap.yourAppName.data.service.RemoteConfigService
import com.rootstrap.yourAppName.ui.common.ImageGridItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ControlViewModel : ViewModel() {
    private val remoteConfigService = RemoteConfigService()
    
    private val _uiState = MutableStateFlow(ControlUiState())
    val uiState: StateFlow<ControlUiState> = _uiState.asStateFlow()

    init {
        loadControlData()
    }

    private fun loadControlData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            remoteConfigService.fetchControlData()
                .onSuccess { controlDataList ->
                    val storageUrl = remoteConfigService.getStorageUrl()
                    val imageGridItems = controlDataList.map { controlData ->
                        ImageGridItem.fromRemoteUrl(
                            id = controlData.id,
                            title = "Control ${controlData.id}",
                            imageUrl = "$storageUrl${controlData.banner}"
                        )
                    }
                    
                    _uiState.value = _uiState.value.copy(
                        controls = imageGridItems,
                        isLoading = false,
                        error = null
                    )
                }
                .onFailure { exception ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = "Something went wrong"
                    )
                }
        }
    }

    fun retry() {
        loadControlData()
    }
}

data class ControlUiState(
    val controls: List<ImageGridItem> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
