package local.ak.mytodoapp.ui.home

import androidx.compose.material.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import local.ak.mytodoapp.ui.database.Task
import android.app.Activity
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp




@Composable
fun TaskCard(
    task: Task,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    onToggleDone: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()

            .padding(8.dp)  ,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, Color(0xFFAAAAAA)),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF212121) // Dark background
        )
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Circle indicator (done/not done)
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .clip(CircleShape)
                    .border(
                        width = 2.dp,
                        color = if (task.isDone) Color.Green else Color.Red,
                        shape = CircleShape
                    )
                    .background(if (task.isDone) Color.Green else Color.Transparent)
                    .clickable { onToggleDone() }
            )

            Spacer(modifier = Modifier.width(12.dp))

            // Task title
            Text(
                text = task.title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                textDecoration = if (task.isDone) TextDecoration.LineThrough else null,
                color = Color(0xFFE5E5E5),
                modifier = Modifier.weight(1f)
            )

            // Edit icon
            IconButton(onClick = onEditClick) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "Edit",
                    tint = Color(0xFFFFFFFF)
                )
            }

            // Delete icon
            IconButton(onClick = onDeleteClick) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete",
                    tint = Color(0xFFFFFFFF)
                )
            }
        }
    }
}
