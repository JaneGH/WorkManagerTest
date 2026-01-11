package com.example.workmanagertest.ui.theme.data.mapper

import com.example.workmanagertest.ui.theme.data.remote.PostDto
import com.example.workmanagertest.ui.theme.data.local.PostEntity
import com.example.workmanagertest.ui.theme.domain.Post

fun PostEntity.toDomain() = Post(
    id = this.id,
    title = this.title,
    body = this.body,
    userId = this.userId
)

fun PostDto.toEntity() = PostEntity(
    id = this.id,
    title = this.title,
    body = this.body,
    userId = this.userId
)
