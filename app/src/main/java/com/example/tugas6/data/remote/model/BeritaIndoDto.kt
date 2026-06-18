package com.example.tugas6.data.remote.model

import com.example.tugas6.domain.model.Post
import kotlinx.serialization.Serializable

@Serializable
data class BeritaIndoResponse(
    val success: Boolean? = true,
    val message: String? = null,
    val data: BeritaData? = null
)

@Serializable
data class BeritaData(
    val posts: List<BeritaIndoData> = emptyList()
)

@Serializable
data class BeritaIndoData(
    val title: String? = "",
    val link: String? = "",
    val description: String? = "",
    val pubDate: String? = "",
    val thumbnail: String? = ""
)

fun BeritaIndoData.toDomain(index: Int) = Post(
    userId = 1,
    id = index,
    title = title ?: "Tanpa Judul",
    body = description ?: "Tidak ada deskripsi"
)
