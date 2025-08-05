package com.example.app2testcompose.room

import android.content.Context
import androidx.room.Room
import com.example.app2testcompose.dao.NoteDao
import com.example.app2testcompose.dao.UserDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RoomDatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppRoomDatabase{
        return Room.databaseBuilder(
            context,
            AppRoomDatabase::class.java,
            "tasks-db"
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    fun provideUserDao(database: AppRoomDatabase): UserDao {
        return database.userDao()
    }
    
    @Provides
    fun provideNoteDao(database: AppRoomDatabase): NoteDao {
        return database.noteDao()
    }

}