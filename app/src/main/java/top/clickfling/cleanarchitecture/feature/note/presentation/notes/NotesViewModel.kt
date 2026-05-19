package top.clickfling.cleanarchitecture.feature.note.presentation.notes

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import top.clickfling.cleanarchitecture.feature.note.domain.model.Note
import top.clickfling.cleanarchitecture.feature.note.domain.useCase.NoteUseCases
import top.clickfling.cleanarchitecture.feature.note.domain.util.NoteOrder
import javax.inject.Inject

@HiltViewModel
class NotesViewModel @Inject constructor(
  private val noteUseCases: NoteUseCases
): ViewModel() {
  var state by mutableStateOf(NotesState())
    private set

  private var recentlyDeletedNote: Note? = null
  private var getNotesJob: Job? = null

  init {
     getNotes(state.noteOrder)
  }

  fun onEvent(event: NotesEvent) {
    when(event) {
      is NotesEvent.DeleteNode -> {
        viewModelScope.launch {
          noteUseCases.deleteNote(event.note)
          recentlyDeletedNote = event.note
        }
      }

      is NotesEvent.Order -> {
        if (state.noteOrder == event.noteOrder) {
          return
        }
        getNotes(event.noteOrder)
      }

      is NotesEvent.RestoreNote -> {
        viewModelScope.launch {
          noteUseCases.addNote(recentlyDeletedNote ?: return@launch)
          recentlyDeletedNote = null
        }
      }

      is NotesEvent.ToggleOrderSelection -> {
        state = state.copy(
          isOrderSectionVisible = !state.isOrderSectionVisible
        )
      }
    }
  }

  private fun getNotes(order: NoteOrder) {
    getNotesJob?.cancel()
    getNotesJob = noteUseCases.getNotes(order)
      .onEach { notes ->
        state = state.copy(
          notes = notes,
          noteOrder = order
        )
      }
      .launchIn(viewModelScope)
  }
}