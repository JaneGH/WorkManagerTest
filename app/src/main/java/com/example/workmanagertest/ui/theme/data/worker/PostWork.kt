package com.example.workmanagertest.ui.theme.data.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import com.example.workmanagertest.ui.theme.data.datasource.PostLocalDataSource
import com.example.workmanagertest.ui.theme.data.datasource.PostRemoteDataSource
import com.example.workmanagertest.ui.theme.data.local.AppDatabase
import com.example.workmanagertest.ui.theme.data.remote.ApiService
import com.example.workmanagertest.ui.theme.data.repository.PostRepository
import kotlinx.coroutines.delay

class PostWork(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result =
        try {
            val database = AppDatabase.getDatabase(applicationContext)
            val local = PostLocalDataSource(database.postDao())
            val remote = PostRemoteDataSource(ApiService.getInstance())

            val repository = PostRepository(remote, local)
            repository.refreshPosts()
            for (i in 1 .. 100 step 5){
                val progressData = workDataOf("progress" to i)
                setProgress(progressData)
                delay(20)
            }
            setProgress(workDataOf("progress" to 100))
            Result.success()
        } catch (e: Exception) {
            Result.failure()
        }
}