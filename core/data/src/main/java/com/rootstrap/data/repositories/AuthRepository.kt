package com.rootstrap.data.repositories

import com.rootstrap.data.network.AuthApi
import com.rootstrap.domain.models.reponse.UserModel
import com.rootstrap.domain.models.request.LoginRequestModel
import com.rootstrap.domain.repositories.IAuthRepository
import kotlinx.coroutines.delay

class AuthRepository(private val authApi: AuthApi) : IAuthRepository{
    override suspend fun login(request: LoginRequestModel): UserModel {
        delay(3000)
        return  UserModel(
            id = 1,
            name = "User $1",
            email = "user$1@example.com",
            avatarUrl = "https://i.pravatar.cc/150?img=$1"
        )//authApi.login(request)
    }
}
