package com.rootstrap.domain.models.request

class LoginRequestModel (
    val username: String,
    val password: String,
    val rememberMe: Boolean = true
)