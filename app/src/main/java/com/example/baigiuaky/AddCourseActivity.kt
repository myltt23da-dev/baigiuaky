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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.firebase.firestore.FirebaseFirestore

class AddCourseActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AddCourseUI(this) }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCourseUI(context: Context) {
    val currentContext = LocalContext.current
    val activity = currentContext.findActivity() as? ComponentActivity
    val db = FirebaseFirestore.getInstance()

    var name by remember { mutableStateOf("") }
    var duration by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var imageUrl by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("THÊM KHÓA HỌC") },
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
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(20.dp))
            TextField(value = name, onValueChange = { name = it }, label = { Text("Tên khóa học") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(10.dp))
            TextField(value = duration, onValueChange = { duration = it }, label = { Text("Thời lượng") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(10.dp))
            TextField(value = description, onValueChange = { description = it }, label = { Text("Mô tả") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
            Spacer(Modifier.height(10.dp))
            TextField(value = imageUrl, onValueChange = { imageUrl = it }, label = { Text("Link ảnh (URL)") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(20.dp))

            Button(
                onClick = {
                    if (name.isBlank() || duration.isBlank()) {
                        Toast.makeText(context, "Vui lòng nhập đủ thông tin!", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    val newCourse = mapOf(
                        "name" to name,
                        "duration" to duration,
                        "description" to description,
                        "imageUrl" to imageUrl
                    )
                    db.collection("Courses").add(newCourse)
                        .addOnSuccessListener {
                            Toast.makeText(context, "Thêm thành công!", Toast.LENGTH_SHORT).show()
                            activity?.finish()
                        }
                        .addOnFailureListener {
                            Toast.makeText(context, "Lỗi: ${it.message}", Toast.LENGTH_SHORT).show()
                        }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("THÊM KHÓA HỌC")
            }
        }
    }
}
