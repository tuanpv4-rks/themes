package com.rootstrap.yourAppName.ui

import androidx.lifecycle.viewModelScope
import com.rootstrap.domain.errors.GlobalNotifier
import com.rootstrap.yourAppName.ui.base.BaseViewModel
import com.rootstrap.yourAppName.ui.base.EmptyUiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AppActivityViewModel(
    private val globalNotifier: GlobalNotifier
) : BaseViewModel<EmptyUiState, Nothing>(EmptyUiState, globalNotifier) {

    private val _loading = MutableStateFlow(true)
    val loading: StateFlow<Boolean> = _loading.asStateFlow()

    init {
        viewModelScope.launch {
            delay(3_000L)
            _loading.emit(false)
        }
    }

    fun clearErrorNotification(){
        globalNotifier.notify(null)
    }
}
