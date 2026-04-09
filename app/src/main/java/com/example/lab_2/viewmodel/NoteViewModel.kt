package com.example.lab_2.viewmodel

import androidx.lifecycle.ViewModel
import com.example.lab_2.model.Note
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class NoteViewModel : ViewModel() {

    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>> = _notes.asStateFlow()

    val expandedNoteId: MutableStateFlow<Int?> = MutableStateFlow(null)

    private var nextId = 1

    fun addNote(text: String) {
        if (text.isBlank()) return

        val time = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())

        val note = Note(
            id = nextId++,
            text = text.trim(),
            time = time
        )
        _notes.value = _notes.value + note
    }

    fun updateNote(updatedNote: Note) {
        _notes.value = _notes.value.map {
            if (it.id == updatedNote.id) updatedNote else it
        }
    }

    fun toggleExpand(id: Int) {
        expandedNoteId.value = if (expandedNoteId.value == id) null else id
    }

    fun deleteNote(id: Int) {
        if (expandedNoteId.value == id) expandedNoteId.value = null
        _notes.value = _notes.value.filter { it.id != id }
    }
}