package com.example.workmanagertest.ui.theme

import com.example.workmanagertest.ui.theme.domain.Post

data class PostUiState (
    val loading: Boolean = true,
    val posts:List<Post> = emptyList(),
    val error: String? = null,
    val progress: Int = 100
)