package com.adbcommand.todoapp.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.adbcommand.todoapp.common.UIEvent
import kotlinx.coroutines.flow.collectLatest

@Composable
fun AddEditUser(
    navController: NavController,
    viewModel: AddEditUserViewModel = hiltViewModel()
) {
    LaunchedEffect(Unit) {
        viewModel.uiEvent.collectLatest { result ->
            when(result){
                is UIEvent.PopBackStack -> {
                    navController.popBackStack()
                }
                else -> Unit
            }
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(it)
        ) {
            OutlinedTextField(value = viewModel.email, onValueChange = {viewModel.onEvent(AddEditEvent.OnEmailChange(it))}, placeholder = { Text(text = "Email") })
            OutlinedTextField(value = viewModel.name, onValueChange = {viewModel.onEvent(AddEditEvent.OnNameChange(it))}, placeholder = { Text(text = "Name") })
            OutlinedTextField(value = viewModel.phone, onValueChange = {viewModel.onEvent(AddEditEvent.OnPhoneChange(it))}, placeholder = { Text(text = "Phone") })

            Button(onClick = {viewModel.onEvent(AddEditEvent.OnCreateUser(viewModel.name, viewModel.email, viewModel.phone))}) {
                Text(text = "Save")
            }
        }
    }
}