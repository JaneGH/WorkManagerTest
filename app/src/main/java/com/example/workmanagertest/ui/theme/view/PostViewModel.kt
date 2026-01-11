package com.example.workmanagertest.ui.theme.view

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.application
import androidx.lifecycle.viewModelScope
import androidx.work.Constraints
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.example.workmanagertest.ui.theme.PostUiState
import com.example.workmanagertest.ui.theme.data.worker.PostWork
import com.example.workmanagertest.ui.theme.data.repository.PostRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.util.UUID

class PostViewModel (application: Application, val repository: PostRepository) : AndroidViewModel(application) {
    private  val _uiState = MutableStateFlow(PostUiState())
    private var reqId: UUID? = null
    val uiState: StateFlow<PostUiState> = _uiState

    init {
        runUploading()
        observeWorkProgress()
        observePosts()
    }

    private fun runUploading() {
        val constraints = Constraints.Builder()
            .setRequiresCharging(true)
            .build()

        val request = OneTimeWorkRequestBuilder<PostWork>()
            .setConstraints(constraints)
            .build()

        reqId = request.id

        WorkManager.getInstance(getApplication())
            .enqueue(request)
    }

    private fun observeWorkProgress() {
        val id = reqId ?: return

        viewModelScope.launch {
            WorkManager.getInstance(getApplication())
                .getWorkInfoByIdFlow(id)
                .collect { workInfo ->
                    val progress = workInfo
                        ?.progress
                        ?.getInt("progress", 100)
                        ?: 100

                    _uiState.value = _uiState.value.copy(progress = progress)
                }
        }
    }

    private fun observePosts() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(loading = true)

            try {
                repository.observePosts().collectLatest { posts ->
                    _uiState.value = _uiState.value.copy(
                        loading = false,
                        error = null,
                        posts = posts
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    loading = false,
                    error = e.message
                )
            }
        }
    }
}
