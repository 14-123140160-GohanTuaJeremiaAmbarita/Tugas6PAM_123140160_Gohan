package com.example.tugas6.data.remote.model

import com.example.tugas6.domain.model.User
import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    val id: Int,
    val name: String,
    val username: String,
    val email: String
)

fun UserDto.toDomain() = User(
    id = id,
    name = name,
    email = email
)
