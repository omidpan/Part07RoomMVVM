package ca.qc.chc.andriond.part07roommvvm.viewmodel

import androidx.lifecycle.ViewModel
import ca.qc.chc.andriond.part07roommvvm.repository.NoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject
import androidx.lifecycle.viewModelScope
import ca.qc.chc.andriond.part07roommvvm.model.Note
import kotlinx.coroutines.launch

@HiltViewModel
class NoteViewModel @Inject constructor(private val repository: NoteRepository)
    : ViewModel() {

    val notes = repository
        .getNotes()
        .stateIn(scope = viewModelScope,
            started = SharingStarted.Lazily,
            initialValue = emptyList()
        )

    fun addNote(note: Note) = viewModelScope.launch {
        repository.addNote(note)
    }

    fun removeNote(note: Note) = viewModelScope.launch {
        repository.removeNote(note)
    }

    fun updateNote(note: Note) = viewModelScope.launch {
        repository.updateNote(note)
    }
}