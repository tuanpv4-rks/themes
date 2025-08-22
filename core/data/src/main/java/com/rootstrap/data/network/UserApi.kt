package com.rootstrap.data.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.http.GET

// TODO Replace following classes with yours and use in repositories.
interface UserApi {
    @GET("user")
    suspend fun getUser(): UserResponse
}

@Serializable
data class UserResponse(
    @SerialName("id") val id: String
)