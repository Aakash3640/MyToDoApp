package local.ak.mytodoapp.ui.database

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "task")
data class Task(
    @PrimaryKey(autoGenerate = true) val id : Int=0,
    val title : String,
    val message : String,
    val isDone : Boolean = false
)
