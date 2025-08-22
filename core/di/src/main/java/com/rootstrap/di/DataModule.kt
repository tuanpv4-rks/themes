package com.rootstrap.di

import android.content.Context
import com.rootstrap.data.local.AppDatabase
import com.rootstrap.data.network.ApiProvider
import com.rootstrap.data.network.AuthInterceptor
import com.rootstrap.data.network.HttpClientProvider
import com.rootstrap.data.network.HttpClientProviderImpl
import com.rootstrap.data.store.PreferencesDataStore
import com.rootstrap.data.utils.Constants.MegaBytes50
import com.rootstrap.domain.errors.GlobalNotifier
import kotlinx.coroutines.Dispatchers
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.Json
import okhttp3.Cache
import org.koin.android.ext.koin.androidApplication
import org.koin.android.ext.koin.androidContext
import org.koin.core.scope.Scope
import org.koin.dsl.module

val dataModule = module {
    single { androidApplication().resources }
    single { GlobalNotifier() }
    single { createJson() }
    single { createPreferencesDataStore() }
    single { AuthInterceptor(get()) }
    single<HttpClientProvider> { createHttpClientProvider() }
    // ✅ Room Database
    single { provideDatabase(get()) }
    single { get<AppDatabase>().userDao() }
    // ✅ Retrofit Database
    single { createApiProvider() }
    single { get<ApiProvider>().userApi }
    single { get<ApiProvider>().authApi }

    factory { Cache(androidApplication().cacheDir, MegaBytes50) }
//    factory<ErrorHandler> {
//        CoroutineErrorHandler(
//            globalNotifier = get()
//        )
//    }
}

@OptIn(ExperimentalSerializationApi::class)
private fun createJson() = Json {
    explicitNulls = false
    ignoreUnknownKeys = true
    isLenient = true
    useAlternativeNames = false
}

private fun Scope.createApiProvider() = ApiProvider(
    json = get(),
    httpClientProvider = get()
)

private fun Scope.createPreferencesDataStore() = PreferencesDataStore(
    coroutineDispatcher = Dispatchers.IO,
    context = androidContext(),
    preferencesFileName = "app_prefs"
)

private fun Scope.createHttpClientProvider() =
    HttpClientProviderImpl(
        cache = get(),
        authInterceptor = get()
    )

private fun provideDatabase(context: Context): AppDatabase {
    return AppDatabase.createDatabase(context)
}