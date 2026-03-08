package com.adbcommand.todoapp.common

sealed class UIEvent {
    data class Navigate(val route: String): UIEvent()
    data object PopBackStack: UIEvent()
}