package com.example.app2testcompose.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.app2testcompose.modelEntity.Note
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {

    @Query("SELECT * FROM Notes WHERE ownerUserId = :userId")
    fun getAllNotesByUserId(userId: Int): Flow<List<Note>>

    @Update
    suspend fun updateNoteById(note: Note): Int

    @Insert
    suspend fun deleteNote(note: Note)

    @Insert
    suspend fun saveNote(note: Note): Long
}