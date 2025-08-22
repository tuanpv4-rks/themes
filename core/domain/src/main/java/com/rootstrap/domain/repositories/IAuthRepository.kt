package com.rootstrap.domain.repositories

import com.rootstrap.domain.models.reponse.UserModel
import com.rootstrap.domain.models.request.LoginRequestModel

interface IAuthRepository {
    suspend fun login(request: LoginRequestModel): UserModel
}
