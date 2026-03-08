package com.adbcommand.todoapp.repository

import com.adbcommand.todoapp.data.local.UserEntity
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    suspend fun insertUser(user: UserEntity)
    suspend fun getUserById(id: Int?): UserEntity?
    suspend fun deleteUser(user: UserEntity)
    fun getAllUsers(): Flow<List<UserEntity>>
}

