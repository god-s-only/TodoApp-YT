package com.adbcommand.todoapp.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.adbcommand.todoapp.common.UIEvent
import com.adbcommand.todoapp.data.local.UserEntity

@Composable
fun TodoListScreen(
    viewModel: TodoListScreenViewModel = hiltViewModel(),
    navController: NavController
) {
    val users = viewModel.users.collectAsState(initial = emptyList())
    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { result ->
            when(result){
                is UIEvent.Navigate -> {
                    navController.navigate(result.route)
                }
                else -> Unit
            }
        }
    }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        floatingActionButton = {
            FloatingActionButton(onClick = {viewModel.onEvent(TodoListEvent.OnAddClick)}) {
                Icon(imageVector = Icons.Filled.Add, contentDescription = null)
            }
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
        ) {
            LazyColumn{
                items(users.value){ user ->
                    UserItem(
                        user = user,
                        onEvent = viewModel::onEvent
                    )
                }
            }
        }
    }
}

@Composable
fun UserItem(
    user: UserEntity,
    onEvent: (TodoListEvent) -> Unit
    ) {
    Row(
        modifier = Modifier.fillMaxWidth()
            .clickable{
                onEvent(TodoListEvent.OnUserClick(user))
            },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
        ) {
            Text(text = user.name)
            Text(text = user.phone.toString())
            Text(text = user.email)
        }
        IconButton(onClick = {onEvent(TodoListEvent.OnDeleteUser(user))}) {
            Icon(imageVector = Icons.Filled.Delete, contentDescription = null, tint = Color.White)
        }
    }
}