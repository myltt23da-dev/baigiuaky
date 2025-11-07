package com.example.baigiuaky

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

class CourseDetailsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val id = intent.getStringExtra("courseID") ?: ""
        val name = intent.getStringExtra("courseName") ?: ""
        val duration = intent.getStringExtra("courseDuration") ?: ""
        val description = intent.getStringExtra("courseDescription") ?: ""
        val imageUrl = intent.getStringExtra("imageUrl") ?: ""

        setContent {
            CourseDetailUI(this, id, name, duration, description, imageUrl)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CourseDetailUI(context: Context, id: String, name: String, duration: String, description: String, imageUrl: String) {
    val currentContext = LocalContext.current
    val activity = currentContext.findActivity() as? ComponentActivity

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("CHI TIẾT KHÓA HỌC") },
                navigationIcon = {
                    IconButton(onClick = { activity?.finish() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Quay lại")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AsyncImage(model = imageUrl, contentDescription = null, modifier = Modifier.fillMaxWidth().height(200.dp))
            Spacer(Modifier.height(8.dp))
            Text("Tên: $name", style = MaterialTheme.typography.titleMedium)
            Text("Thời lượng: $duration")
            Spacer(Modifier.height(8.dp))
            Text("Mô tả: $description")
            Spacer(Modifier.height(16.dp))
            Button(
                onClick = {
                    val intent = Intent(context, UpdateCourse::class.java).apply {
                        putExtra("courseID", id)
                        putExtra("courseName", name)
                        putExtra("courseDuration", duration)
                        putExtra("courseDescription", description)
                        putExtra("imageUrl", imageUrl)
                    }
                    context.startActivity(intent)
                    activity?.finish()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("CẬP NHẬT / XOÁ")
            }
        }
    }
}
