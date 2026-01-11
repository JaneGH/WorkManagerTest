package com.example.workmanagertest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.work.Constraints
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.example.workmanagertest.ui.theme.PostUiState
import com.example.workmanagertest.ui.theme.WorkManagerTestTheme
import com.example.workmanagertest.ui.theme.view.PostViewModel
import com.example.workmanagertest.ui.theme.view.PostViewModelFactory
import java.util.concurrent.TimeUnit
import kotlin.getValue

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        val vm: PostViewModel by viewModels{PostViewModelFactory(
            application = application
        )}
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WorkManagerTestTheme {
                PostScreen(vm)
            }
        }
    }
}

@Composable
fun PostScreen(vm: PostViewModel) {
    val uiState = vm.uiState.collectAsState()

    when {
        uiState.value.progress !=100 ->{
           LinearProgressIndicator(
               progress =  {uiState.value.progress/100f},
               modifier = Modifier.fillMaxWidth().systemBarsPadding()
           )
        }
        

        uiState.value.error!=null -> {
            Text("Error $uiState.value.error",
                    modifier = Modifier.systemBarsPadding()
            )
        }

        uiState.value.loading -> {
            Box(
               modifier =  Modifier.fillMaxSize(),
                       contentAlignment =  Alignment.Center
            ) {
                CircularProgressIndicator(
                    modifier = Modifier
                        .fillMaxSize(0.10f)
                )
            }
        }

        uiState.value.posts.isNotEmpty()-> {
            LazyColumn(
                modifier = Modifier.systemBarsPadding()
                    .padding(horizontal = 10.dp)
            ){
                items(uiState.value.posts) {
                    item->
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleMedium)
                    Text(text = item.body,
                        style = MaterialTheme.typography.bodyMedium)
                }
            }
        }

    }


}

