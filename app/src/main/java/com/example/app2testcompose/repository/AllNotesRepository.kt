package com.example.app2testcompose.repository

import com.example.app2testcompose.dao.NoteDao
import com.example.app2testcompose.modelEntity.Note
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AllNotesRepository @Inject constructor(private val noteDao: NoteDao) {

    fun getAllNotesByUserId(userId: Int): Flow<List<Note>> = noteDao.getAllNotesByUserId(userId)

}