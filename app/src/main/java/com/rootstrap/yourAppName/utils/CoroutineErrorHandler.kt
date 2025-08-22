package com.rootstrap.yourAppName.utils

import android.util.Log
import com.rootstrap.domain.errors.ErrorHandler
import com.rootstrap.domain.errors.ErrorNotification
import com.rootstrap.domain.errors.ErrorType
import com.rootstrap.domain.errors.GlobalNotifier
import java.net.UnknownHostException
import kotlin.coroutines.CoroutineContext

/**
 * CoroutineErrorHandler is a class that handles uncaught exceptions in coroutines.
 * For more information of how to use it go to [ErrorHandler].
 */
class CoroutineErrorHandler(
    private val globalNotifier: GlobalNotifier
) : ErrorHandler() {

    override fun handleException(context: CoroutineContext, exception: Throwable) {
        val errorNotification = when (exception) {
            // add your custom exceptions here
            is UnknownHostException -> ErrorNotification(
                ErrorType.NetworkError
            )
            else -> ErrorNotification(
                ErrorType.UnknownError(exception)
            )
        }

        Log.e("ErrorHandler", "Error happened: ${exception.message} ")

        globalNotifier.notify(errorNotification)
    }
}
