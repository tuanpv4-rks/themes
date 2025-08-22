package com.rootstrap.yourAppName.ui.base

import android.util.Log
import androidx.lifecycle.LifecycleObserver
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rootstrap.domain.errors.ErrorHandler
import com.rootstrap.domain.errors.ErrorNotification
import com.rootstrap.domain.errors.ErrorType
import com.rootstrap.domain.errors.GlobalNotifier
import com.rootstrap.yourAppName.utils.CoroutineErrorHandler
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.handleCoroutineException
import kotlinx.coroutines.launch

open class BaseViewModel<UiStateType : UiState, NavigationEventT : Any>(
    initialUiState: UiStateType,
    private val globalNotifier: GlobalNotifier,
) : ViewModel(), LifecycleObserver {
    val errorNotification = globalNotifier.errorFlow
    val isLoading = globalNotifier.isLoading

    private val _uiStateFlow = MutableStateFlow(initialUiState)
    val uiStateFlow = _uiStateFlow.asStateFlow()

    private val _eventFlow = Channel<NavigationEventT?>()
    val eventFlow = _eventFlow.receiveAsFlow()

    protected val uiState: UiStateType
        get() = _uiStateFlow.value

    protected fun updateUiState(function: (state: UiStateType) -> UiStateType) {
        _uiStateFlow.update(function)
    }

    protected fun pushEvent(event: NavigationEventT?) {
        viewModelScope.launch {
            _eventFlow.send(event)
        }
    }

    protected fun <T> launch(
        block: suspend () -> T,
        onSuccess: (T) -> Unit = {},
        onError: ((Throwable?) -> Unit?)? = null
    ) {
        val errorHandler = CoroutineErrorHandler(globalNotifier)
        viewModelScope.launch(errorHandler) {
            globalNotifier.showLoading()
            try {
                val result = block()
                onSuccess(result)
            } catch (e: Exception) {
                if (onError != null){
                    onError(e)
                }
                globalNotifier.notify(ErrorNotification(ErrorType.UnknownError(e)))
            } finally {
                globalNotifier.hideLoading()
            }
        }
    }
}

interface UiState
object EmptyUiState : UiState