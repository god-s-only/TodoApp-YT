package com.adbcommand.todoapp.repository

import com.adbcommand.todoapp.data.local.UserDAO
import com.adbcommand.todoapp.data.local.UserEntity
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow

class UserRepositoryImpl @Inject constructor(private val userDao: UserDAO): UserRepository {
    override suspend fun insertUser(user: UserEntity) {
        userDao.insertUser(user)
    }

    override suspend fun getUserById(id: Int?): UserEntity? {
        return  userDao.getUserById(id)
    }

    override suspend fun deleteUser(user: UserEntity) {
        userDao.deleteUser(user)
    }

    override fun getAllUsers(): Flow<List<UserEntity>> {
        return userDao.getAllUsers()
    }
}