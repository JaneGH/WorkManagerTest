package com.example.workmanagertest.ui.theme.data.repository

import com.example.workmanagertest.ui.theme.data.datasource.PostLocalDataSource
import com.example.workmanagertest.ui.theme.data.datasource.PostRemoteDataSource
import com.example.workmanagertest.ui.theme.data.mapper.toDomain
import com.example.workmanagertest.ui.theme.data.mapper.toEntity
import com.example.workmanagertest.ui.theme.domain.Post
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PostRepository (private val remote: PostRemoteDataSource,
                                     private val local: PostLocalDataSource
)  {

     fun observePosts(): Flow<List<Post>> {
        return local.getPosts()
            .map { entities ->
                entities.map { it.toDomain() }
            }
    }

     suspend fun refreshPosts() {
        val remotePosts = remote.getRemoteData()
        val entities = remotePosts.map { it.toEntity() }
        local.savePost(entities)
    }
}