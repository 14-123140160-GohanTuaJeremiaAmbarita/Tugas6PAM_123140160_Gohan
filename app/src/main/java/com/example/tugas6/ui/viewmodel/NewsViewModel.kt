package com.example.tugas6.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tugas6.data.remote.NewsRepository
import com.example.tugas6.data.remote.NewsRepositoryImpl
import com.example.tugas6.domain.model.Post
import com.example.tugas6.domain.model.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class NewsUiState {
    object Loading : NewsUiState()
    data class Success(val posts: List<Post>) : NewsUiState()
    data class Error(val message: String) : NewsUiState()
}

sealed class DetailUiState {
    object Loading : DetailUiState()
    data class Success(val post: Post, val user: User) : DetailUiState()
    data class Error(val message: String) : DetailUiState()
}

class NewsViewModel(
    private val repository: NewsRepository = NewsRepositoryImpl()
) : ViewModel() {

    private val _newsState = MutableStateFlow<NewsUiState>(NewsUiState.Loading)
    val newsState: StateFlow<NewsUiState> = _newsState.asStateFlow()

    private val _detailState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val detailState: StateFlow<DetailUiState> = _detailState.asStateFlow()

    private var postsCache: List<Post>? = null
    private val usersCache = mutableMapOf<Int, User>()

    init {
        fetchPosts()
    }

    fun fetchPosts() {
        viewModelScope.launch {
            if (postsCache == null) {
                _newsState.value = NewsUiState.Loading
            } else {
                _newsState.value = NewsUiState.Success(postsCache!!)
            }

            repository.getPosts()
                .onSuccess { posts ->
                    postsCache = posts
                    _newsState.value = NewsUiState.Success(posts)
                }
                .onFailure { error ->
                    if (postsCache == null) {
                        _newsState.value = NewsUiState.Error(error.message ?: "Periksa koneksi internet Anda")
                    }
                }
        }
    }

    fun addNews(title: String, body: String) {
        viewModelScope.launch {
            val newPost = Post(
                userId = 1,
                id = (postsCache?.maxOfOrNull { it.id } ?: 0) + 1,
                title = title,
                body = body
            )
            
            repository.addPost(newPost)
                .onSuccess {
                    postsCache = listOf(newPost) + (postsCache ?: emptyList())
                    _newsState.value = NewsUiState.Success(postsCache!!)
                }
        }
    }

    fun fetchPostDetail(postId: Int) {
        viewModelScope.launch {
            _detailState.value = DetailUiState.Loading
            
            val post = postsCache?.find { it.id == postId }
            
            if (post != null) {
                val cachedUser = usersCache[post.userId]
                if (cachedUser != null) {
                    _detailState.value = DetailUiState.Success(post, cachedUser)
                    return@launch
                }

                repository.getUser(post.userId)
                    .onSuccess { user ->
                        usersCache[post.userId] = user
                        _detailState.value = DetailUiState.Success(post, user)
                    }
                    .onFailure { _ ->
                        _detailState.value = DetailUiState.Error("Info penulis tidak tersedia")
                    }
            } else {
                _detailState.value = DetailUiState.Error("Data berita tidak ditemukan")
            }
        }
    }
}
