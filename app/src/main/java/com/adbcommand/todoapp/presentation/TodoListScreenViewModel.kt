package com.adbcommand.todoapp.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adbcommand.todoapp.common.UIEvent
import com.adbcommand.todoapp.data.local.UserEntity
import com.adbcommand.todoapp.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

@HiltViewModel
class TodoListScreenViewModel @Inject constructor(private val repository: UserRepository): ViewModel() {
    private val _uiEvent = Channel<UIEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    val users = repository.getAllUsers()

    fun onEvent(event: TodoListEvent){
        when(event){
            is TodoListEvent.OnDeleteUser -> {
                viewModelScope.launch {
                    repository.deleteUser(event.user)
                }
            }
            is TodoListEvent.OnUserClick -> {
                sendUIEvent(UIEvent.Navigate("add_edit_user?userId=${event.user.id}"))
            }
            is TodoListEvent.OnAddClick -> {
                sendUIEvent(UIEvent.Navigate("add_edit_user"))
            }
        }
    }

    private fun sendUIEvent(event: UIEvent){
        viewModelScope.launch {
            _uiEvent.send(event)
        }
    }
}


sealed class TodoListEvent{
    data class OnDeleteUser(val user: UserEntity): TodoListEvent()
    data class OnUserClick(val user: UserEntity): TodoListEvent()
    data object OnAddClick: TodoListEvent()
}
