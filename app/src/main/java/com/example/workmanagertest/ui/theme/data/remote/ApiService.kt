package com.example.workmanagertest.ui.theme.data.remote

import com.example.workmanagertest.ui.theme.data.remote.PostDto
import retrofit2.http.GET

interface ApiService {
    @GET("posts")
    suspend fun getPosts(): List<PostDto>

    companion object{
        fun getInstance(): ApiService{
            return ApiClient.retrofit.create(ApiService::class.java)
        }
    }
}