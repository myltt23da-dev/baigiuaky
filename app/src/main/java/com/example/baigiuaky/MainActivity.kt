package com.example.baigiuaky

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CourseListScreen(
                onItemClick = { course ->
                    val intent = Intent(this, CourseDetailsActivity::class.java).apply {
                        putExtra("courseID", course.id)
                        putExtra("courseName", course.name)
                        putExtra("courseDuration", course.duration)
                        putExtra("courseDescription", course.description)
                        putExtra("imageUrl", course.imageUrl)
                    }
                    startActivity(intent)
                },
                onAddClick = {
                    startActivity(Intent(this, AddCourseActivity::class.java))
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CourseListScreen(
    onItemClick: (Course) -> Unit,
    onAddClick: () -> Unit
) {
    val db = FirebaseFirestore.getInstance()
    var courseList by remember { mutableStateOf<List<Course>>(emptyList()) }

    DisposableEffect(Unit) {
        val registration = db.collection("Courses").addSnapshotListener { snapshot, exception ->
            if (exception != null) return@addSnapshotListener
            if (snapshot != null) {
                courseList = snapshot.documents.mapNotNull { doc ->
                    doc.toObject(Course::class.java)?.copy(id = doc.id)
                }
            }
        }
        onDispose { registration.remove() }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("DANH SÁCH KHÓA HỌC") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1565C0),
                    titleContentColor = Color.White
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick, containerColor = Color(0xFF1565C0)) {
                Text("+", color = Color.White, style = MaterialTheme.typography.headlineMedium)
            }
        }
    ) { padding ->
        LazyColumn(
            contentPadding = padding,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            if (courseList.isEmpty()) {
                item {
                    Text(
                        "Không có khóa học nào. Hãy thêm mới!",
                        modifier = Modifier.padding(top = 32.dp)
                    )
                }
            }
            items(courseList) { course ->
                CourseItem(course, onItemClick)
            }
        }
    }
}

@Composable
fun CourseItem(course: Course, onItemClick: (Course) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onItemClick(course) }
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            AsyncImage(
                model = course.imageUrl,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            )
            Spacer(Modifier.height(8.dp))
            Text(course.name, style = MaterialTheme.typography.titleMedium)
            Text(course.duration, color = Color.Gray)
        }
    }
}
