package com.adbcommand.todoapp.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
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
class AddEditUserViewModel @Inject constructor(private val repository: UserRepository, savedStateHandle: SavedStateHandle): ViewModel() {
    private val _uiEvent = Channel<UIEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    var email by mutableStateOf("")
        private set
    var phone by mutableStateOf("")
        private set
    var name by mutableStateOf("")
        private set

    var user by mutableStateOf<UserEntity?>(null)

    init {
        savedStateHandle.get<Int>("userId")?.let { id ->
            if(id != -1){
                viewModelScope.launch {
                    repository.getUserById(id)?.let { user ->
                        email = user.email
                        phone = user.phone.toString()
                        name = user.name
                        this@AddEditUserViewModel.user = user
                    }
                }
            }
        }
    }

    fun onEvent(event: AddEditEvent){
        when(event){
            is AddEditEvent.OnCreateUser -> {
                viewModelScope.launch {
                    repository.insertUser(
                        UserEntity(
                            id = user?.id,
                            name = name,
                            email = email,
                            phone = phone.toInt()
                        )
                    )
                    sendUIEvent(UIEvent.PopBackStack)
                }
            }

            is AddEditEvent.OnEmailChange -> {
                email = event.email
            }
            is AddEditEvent.OnNameChange -> {
                name = event.name
            }
            is AddEditEvent.OnPhoneChange -> {
                phone = event.phone
            }
        }
    }

    private fun sendUIEvent(event: UIEvent){
        viewModelScope.launch {
            _uiEvent.send(event)
        }
    }
}


sealed class AddEditEvent{
    data class OnCreateUser(val name: String, val email: String, val phone: String): AddEditEvent()
    data class OnEmailChange(val email: String): AddEditEvent()
    data class OnPhoneChange(val phone: String): AddEditEvent()
    data class OnNameChange(val name: String): AddEditEvent()

}