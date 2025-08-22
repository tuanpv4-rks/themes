package com.rootstrap.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.rootstrap.domain.models.reponse.UserModel

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val email: String
)

fun UserEntity.toDomain(): UserModel {
    return UserModel(id, name, email, "")
}

fun UserModel.toEntity(): UserEntity {
    return UserEntity(id, name, email)
}