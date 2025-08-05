package com.example.app2testcompose.screens.allNotes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app2testcompose.modelEntity.Note
import com.example.app2testcompose.repository.AllNotesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AllNotesViewModel @Inject constructor(private val repo: AllNotesRepository): ViewModel() {

    private val _allNotes = MutableStateFlow<List<Note>>(emptyList())
    val allNotes: MutableStateFlow<List<Note>> = _allNotes

    fun getAllNotesByUserId(userId: Int){
        viewModelScope.launch(Dispatchers.IO) {
            repo.getAllNotesByUserId(userId).collect { result ->
                _allNotes.value = result
            }
        }
    }

}