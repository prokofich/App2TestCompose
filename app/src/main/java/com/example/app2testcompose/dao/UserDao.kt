package com.example.app2testcompose.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.app2testcompose.modelEntity.User
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {

    @Query("SELECT * FROM Users WHERE userId =:userId")
    fun getUserInfoById(userId: Int): Flow<User>

    @Update
    suspend fun updateUser(user: User): Int

    @Delete
    suspend fun deleteUser(user: User): Int

    @Insert
    suspend fun registerUser(user: User): Long

    @Query("SELECT hash_pass FROM Users")
    fun getAllHashPasswords(): List<String>

}