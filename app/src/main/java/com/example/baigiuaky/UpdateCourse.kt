package com.example.baigiuaky

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.google.firebase.firestore.FirebaseFirestore

class UpdateCourse : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val id = intent.getStringExtra("courseID") ?: ""
        val name = intent.getStringExtra("courseName") ?: ""
        val duration = intent.getStringExtra("courseDuration") ?: ""
        val description = intent.getStringExtra("courseDescription") ?: ""
        val imageUrl = intent.getStringExtra("imageUrl") ?: ""

        setContent { UpdateCourseUI(this, id, name, duration, description, imageUrl) }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpdateCourseUI(context: Context, id: String, courseName: String, courseDuration: String, courseDescription: String, imageUrl: String) {
    val currentContext = LocalContext.current
    val activity = currentContext.findActivity() as? ComponentActivity

    var newName by remember { mutableStateOf(courseName) }
    var newDuration by remember { mutableStateOf(courseDuration) }
    var newDescription by remember { mutableStateOf(courseDescription) }
    var newImage by remember { mutableStateOf(imageUrl) }

    val db = FirebaseFirestore.getInstance()
    val ref = db.collection("Courses").document(id)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("CẬP NHẬT KHÓA HỌC") },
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
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TextField(value = newName, onValueChange = { newName = it }, label = { Text("Tên khóa học") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(10.dp))
            TextField(value = newDuration, onValueChange = { newDuration = it }, label = { Text("Thời lượng") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(10.dp))
            TextField(value = newDescription, onValueChange = { newDescription = it }, label = { Text("Mô tả") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(10.dp))
            TextField(value = newImage, onValueChange = { newImage = it }, label = { Text("Link ảnh") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(10.dp))
            if (newImage.isNotEmpty()) {
                AsyncImage(model = newImage, contentDescription = "Ảnh xem trước", modifier = Modifier.fillMaxWidth().height(180.dp))
            }
            Spacer(Modifier.height(16.dp))

            Button(
                onClick = {
                    val data = mapOf(
                        "name" to newName,
                        "duration" to newDuration,
                        "description" to newDescription,
                        "imageUrl" to newImage
                    )
                    ref.update(data)
                        .addOnSuccessListener {
                            Toast.makeText(context, "Cập nhật thành công!", Toast.LENGTH_SHORT).show()
                            activity?.finish()
                        }
                        .addOnFailureListener {
                            Toast.makeText(context, "Lỗi: ${it.message}", Toast.LENGTH_SHORT).show()
                        }
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("LƯU THAY ĐỔI") }

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = {
                    ref.delete()
                        .addOnSuccessListener {
                            Toast.makeText(context, "Đã xoá khóa học!", Toast.LENGTH_SHORT).show()
                            activity?.finish()
                        }
                        .addOnFailureListener {
                            Toast.makeText(context, "Lỗi: ${it.message}", Toast.LENGTH_SHORT).show()
                        }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                modifier = Modifier.fillMaxWidth()
            ) { Text("XOÁ", color = Color.White) }
        }
    }
}
