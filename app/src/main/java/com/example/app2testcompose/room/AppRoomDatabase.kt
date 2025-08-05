package com.example.app2testcompose.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.app2testcompose.dao.NoteDao
import com.example.app2testcompose.dao.UserDao
import com.example.app2testcompose.modelEntity.Note
import com.example.app2testcompose.modelEntity.User

@Database(entities = [Note::class,User::class], version = 13)
abstract class AppRoomDatabase: RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun noteDao(): NoteDao
}