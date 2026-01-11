package com.example.workmanagertest.ui.theme.data.datasource

import com.example.workmanagertest.ui.theme.data.remote.PostDto
import com.example.workmanagertest.ui.theme.data.remote.ApiService

class PostRemoteDataSource(val apiService: ApiService) {
    suspend fun getRemoteData() : List<PostDto>{
        return apiService.getPosts()
    }
}