package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import com.example.myapplication.model.*
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {

    val tasks = remember {
        mutableStateListOf<Task>().apply {
            addAll(TaskData.getTasks())
        }
    }

    val completed = tasks.count { it.status == TaskStatus.DONE }
    val progress = if (tasks.isNotEmpty()) completed.toFloat() / tasks.size else 0f

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF0F172A), Color(0xFF020617))
                )
            )
    ) {

        HeaderSection(progress, completed, tasks.size)

        TaskSection(tasks)
    }
}

@Composable
fun HeaderSection(progress: Float, done: Int, total: Int) {
    Column(modifier = Modifier.padding(24.dp)) {

        Text("FocusFlow", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)
        Text("Smart Daily Tracker", color = Color.Gray)

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF22C55E))
        ) {
            Column(modifier = Modifier.padding(20.dp)) {

                Text("Progress", color = Color.White)

                Text(
                    "$done / $total Task Done",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(10.dp))

                LinearProgressIndicator(
                    progress = progress,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(10.dp)),
                    color = Color.White,
                    trackColor = Color(0xFF4ADE80)
                )
            }
        }
    }
}

@Composable
fun TaskSection(tasks: MutableList<Task>) {

    Column {

        Text(
            "Today Focus",
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 24.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(tasks) { task ->

                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = when (task.status) {
                            TaskStatus.DONE -> Color(0xFF14532D)
                            else -> Color(0xFF1E293B)
                        }
                    ),
                    modifier = Modifier.width(180.dp)
                ) {

                    Column(modifier = Modifier.padding(12.dp)) {

                        Image(
                            painter = painterResource(task.image),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(100.dp)
                                .clip(RoundedCornerShape(12.dp)),
                            contentScale = ContentScale.Crop
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(task.title, color = Color.White, fontWeight = FontWeight.Bold)
                        Text(task.duration, color = Color.Gray, fontSize = 12.sp)

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = getStatusText(task.status),
                            color = getStatusColor(task.status),
                            fontSize = 12.sp
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Button(
                            onClick = {
                                task.status = nextStatus(task.status)
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(getButtonText(task.status))
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

fun nextStatus(status: TaskStatus): TaskStatus {
    return when (status) {
        TaskStatus.PENDING -> TaskStatus.IN_PROGRESS
        TaskStatus.IN_PROGRESS -> TaskStatus.DONE
        TaskStatus.DONE -> TaskStatus.DONE
    }
}

fun getStatusText(status: TaskStatus): String {
    return when (status) {
        TaskStatus.PENDING -> "⏳ Pending"
        TaskStatus.IN_PROGRESS -> "🔥 In Progress"
        TaskStatus.DONE -> "✅ Done"
    }
}

fun getButtonText(status: TaskStatus): String {
    return when (status) {
        TaskStatus.PENDING -> "Start"
        TaskStatus.IN_PROGRESS -> "Finish"
        TaskStatus.DONE -> "Done"
    }
}

fun getStatusColor(status: TaskStatus): Color {
    return when (status) {
        TaskStatus.PENDING -> Color.Gray
        TaskStatus.IN_PROGRESS -> Color(0xFFFACC15)
        TaskStatus.DONE -> Color(0xFF22C55E)
    }
}