package com.rootstrap.di

import com.rootstrap.data.repositories.AuthRepository
import com.rootstrap.data.repositories.HomeRepository
import com.rootstrap.domain.repositories.IAuthRepository
import com.rootstrap.domain.repositories.IHomeRepository
import org.koin.dsl.module

val repositoryModule = module {
    single<IAuthRepository> { AuthRepository(get()) }
    single<IHomeRepository> { HomeRepository(get()) }
}

