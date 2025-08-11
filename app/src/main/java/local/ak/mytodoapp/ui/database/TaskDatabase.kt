package local.ak.mytodoapp.ui.database

import androidx.room.Database
import androidx.room.RoomDatabase


    @Database(entities = [Task::class], version = 2,exportSchema = false)
    abstract class TaskDatabase : RoomDatabase() {
        abstract fun taskDao() : TaskDao
    }