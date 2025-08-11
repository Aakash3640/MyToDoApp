package local.ak.mytodoapp.ui.repository

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import local.ak.mytodoapp.ui.TaskViewModel
import local.ak.mytodoapp.ui.database.Task
import local.ak.mytodoapp.ui.database.TaskDao


class TaskRepository(private val dao : TaskDao) {

    val alltask : Flow<List<Task>> = dao.getAllTask()

    suspend fun insert(task: Task){
        dao.insertTask(task)
    }

        fun getTaskById(id: Int): Flow<Task> {
            return dao.getTaskById(id)
        }
    suspend fun updateTask(task: Task) {
        dao.updateTask(task)
    }

    suspend fun deleteTask(task: Task) {
        dao.deleteTask(task)
    }


    suspend fun toggleTaskDone(id: Int) {
        val task = dao.getTaskById(id).first()
        dao.updateTask(task.copy(isDone = !task.isDone))
    }

}

class TaskViewModelFactory(private val application: Application) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TaskViewModel::class.java)) {
            return TaskViewModel(application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}