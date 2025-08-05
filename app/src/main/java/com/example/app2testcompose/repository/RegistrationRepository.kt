package com.example.app2testcompose.repository

import com.example.app2testcompose.dao.UserDao
import com.example.app2testcompose.modelEntity.User
import javax.inject.Inject

class RegistrationRepository @Inject constructor(private val userDao: UserDao) {

    suspend fun getAllHashPasswords() = userDao.getAllHashPasswords()

    suspend fun registerUser(user: User) = userDao.registerUser(user)

}