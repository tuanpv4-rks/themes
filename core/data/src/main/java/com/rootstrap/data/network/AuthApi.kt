package com.rootstrap.data.network

import com.rootstrap.domain.models.reponse.UserModel
import com.rootstrap.domain.models.request.LoginRequestModel
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface AuthApi {

    @POST("login")
    suspend fun login(@Body request: LoginRequestModel): UserModel
}