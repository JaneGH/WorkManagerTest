package com.example.workmanagertest.ui.theme.data.datasource

import com.example.workmanagertest.ui.theme.data.local.PostDao
import com.example.workmanagertest.ui.theme.data.local.PostEntity
import kotlinx.coroutines.flow.Flow

class PostLocalDataSource (val dao: PostDao) {
    suspend fun savePost(listPost:List<PostEntity>) {
        dao.insertPosts(listPost)
    }

    fun getPosts(): Flow<List<PostEntity>> {
        return dao.getPosts()
    }
}