package local.ak.mytodoapp.ui


import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import local.ak.mytodoapp.ui.database.Task
import local.ak.mytodoapp.ui.theme.backgroundColor
import local.ak.mytodoapp.ui.theme.fabColor
import local.ak.mytodoapp.ui.theme.textColor


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTask(taskId: Int?=null, navController: NavController? = null, viewModel: TaskViewModel? = null) {
    val existingTaskState = viewModel?.getTaskById(taskId ?: -1)?.collectAsState(initial = null)
    val existingTask = existingTaskState?.value
    var title by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var showDialog by remember { mutableStateOf(false) }
    val context = LocalContext.current

    LaunchedEffect(existingTask) {
        existingTask?.let {
            title = it.title
            message = it.message
        }
    }




    // Show AlertDialog when showDialog is true
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text(text = "Confirm Deletion") },
            text = { Text("Are you sure you want to delete this task?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel?.deleteTask(existingTask!!)
                        Toast.makeText(context, "Task deleted", Toast.LENGTH_SHORT).show()
                        showDialog = false
                        navController?.popBackStack()
                    }
                ) {
                    Text("Yes")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    Scaffold(
        containerColor = backgroundColor,
        modifier = Modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(

                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = backgroundColor,
                    titleContentColor = textColor
                ),
                navigationIcon = {
                    IconButton(onClick = { navController?.navigate("homescreen") }) {
                        Icon(Icons.Default.KeyboardArrowLeft, contentDescription = "Back", tint = Color.White)
                    }
                },

                title = {


                    TextField(
                        value = title,
                        onValueChange = { title = it },
                        singleLine = true,
                        textStyle = TextStyle(fontSize = 20.sp),
                        placeholder = { Text("Title") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(end = 16.dp),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor =Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedPlaceholderColor = Color.Gray,
                            unfocusedPlaceholderColor = Color.Gray
                        )
                    )
                },
                actions = {
                    if (taskId != null && existingTask != null){
                        IconButton(onClick = {
                            showDialog = true

                        }){
                            Icon(Icons.Default.Delete, contentDescription = "Delete Task")
                        }
                    }


                }
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                containerColor = fabColor,
                contentColor = Color.White,
                onClick = {
                    if(title.isEmpty()){
                        Toast.makeText(context, "Title cannot be empty", Toast.LENGTH_SHORT).show()
                        return@ExtendedFloatingActionButton
                    }

                    if(taskId!=null && existingTask != null){
                        viewModel?.updateTask(
                            existingTask!!.copy(
                                title = title,
                                message = message
                            )
                        )
                    }else{
                        viewModel?.addTask(
                            Task(
                                title = title,
                                message = message
                            ))
                    }
                    navController?.navigate("homescreen")

                },

                icon = { Icon(Icons.Default.CheckCircle, contentDescription = "Save Task") },
                text = { Text(if (taskId != null && existingTask != null) "Update Task" else "Add Task") },
                shape = RoundedCornerShape(16.dp)
            )
        }


    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize()

        ) {
            Text(
                text = "Write your task below",
                color = Color.White,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Card(
                modifier = Modifier
                    .size(400.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF3E3E3E)
                ),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                TextField(
                    value = message,
                    onValueChange = { message = it },
                    textStyle = TextStyle(fontSize = 18.sp),
                    placeholder = { Text("Task description...") },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp),
                    singleLine = false,
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFF3E3E3E),
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        focusedTextColor =Color.White,
                        unfocusedTextColor = Color.White,
                        focusedPlaceholderColor = Color.Gray,
                        unfocusedPlaceholderColor = Color.Gray
                    )
                )
            }
        }
    }
}
