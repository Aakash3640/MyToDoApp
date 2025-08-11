package local.ak.mytodoapp.ui

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import local.ak.mytodoapp.ui.database.Task
import local.ak.mytodoapp.ui.database.TaskDatabase
import local.ak.mytodoapp.ui.repository.TaskRepository

open class TaskViewModel(application: Application): AndroidViewModel(application) {

    private val database = Room.databaseBuilder(
        application,
        TaskDatabase::class.java,
        "my_todo_app"
    ).fallbackToDestructiveMigration().build()

    private val repository = TaskRepository(database.taskDao())

    open val tasks : StateFlow<List<Task>> = repository.alltask.distinctUntilChanged().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )



    fun toggleTaskDone(taskId: Int) {
        viewModelScope.launch {
            repository.toggleTaskDone(taskId)
        }
    }

    init {
        viewModelScope.launch {
            tasks.collect {
                Log.d("TASKS_FLOW", "Task count: ${it.size}")
            }
        }
    }


    fun addTask(task : Task){
            viewModelScope.launch {
                repository.insert(task)
            }

        }
    fun getTaskById(id: Int): Flow<Task> {
        return repository.getTaskById(id)
    }

    fun updateTask(task: Task) = viewModelScope.launch {
        repository.updateTask(task)
    }

    fun deleteTask(task: Task) = viewModelScope.launch {
        repository.deleteTask(task)

    }


}