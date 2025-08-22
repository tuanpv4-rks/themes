package com.rootstrap.domain.errors

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class GlobalNotifier {
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorFlow = MutableStateFlow<ErrorNotification?>(null)
    val errorFlow: StateFlow<ErrorNotification?> = _errorFlow.asStateFlow()

    fun notify(errorNotification: ErrorNotification?) {
        _errorFlow.update { errorNotification }
    }

    fun showLoading() {
        _isLoading.value = true
    }

    fun hideLoading() {
        _isLoading.value = false
    }
}
