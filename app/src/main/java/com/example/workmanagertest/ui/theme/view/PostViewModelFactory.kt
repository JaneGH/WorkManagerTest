package com.example.workmanagertest.ui.theme.view

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.workmanagertest.ui.theme.data.datasource.PostLocalDataSource
import com.example.workmanagertest.ui.theme.data.datasource.PostRemoteDataSource
import com.example.workmanagertest.ui.theme.data.local.AppDatabase
import com.example.workmanagertest.ui.theme.data.remote.ApiService
import com.example.workmanagertest.ui.theme.data.repository.PostRepository


class PostViewModelFactory (private val application: Application) : ViewModelProvider.Factory {
    val local = PostLocalDataSource(AppDatabase.getDatabase(application).postDao())
    val remote = PostRemoteDataSource(ApiService.getInstance())
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return PostViewModel(application, repository = PostRepository(local = local, remote = remote)) as T
    }
}