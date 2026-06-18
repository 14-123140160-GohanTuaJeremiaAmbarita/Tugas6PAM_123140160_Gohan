package com.example.tugas6.data.remote.model

import com.example.tugas6.domain.model.Post
import kotlinx.serialization.Serializable

@Serializable
data class PostDto(
    val userId: Int,
    val id: Int,
    val title: String,
    val body: String
)

fun PostDto.toDomain() = Post(
    userId = userId,
    id = id,
    title = title,
    body = body
)
