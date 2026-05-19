package top.clickfling.cleanarchitecture.feature.note.presentation.addEditNote

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import top.clickfling.cleanarchitecture.feature.note.domain.model.InvalidNoteException
import top.clickfling.cleanarchitecture.feature.note.domain.model.Note
import top.clickfling.cleanarchitecture.feature.note.domain.useCase.NoteUseCases
import javax.inject.Inject

@HiltViewModel
class AddEditNoteViewModel @Inject constructor(
  private val noteUseCases: NoteUseCases, savedStateHandle: SavedStateHandle
) : ViewModel() {
  var state by mutableStateOf(AddEditNoteState())
    private set

  private val _eventFlow = MutableSharedFlow<UiEvent>()
  val eventFlow = _eventFlow.asSharedFlow()

  private var currentNoteId: Int? = null

  init {
    savedStateHandle.get<Int>("noteId")?.let { noteId ->
      if (noteId == -1) return@let

      viewModelScope.launch {
        noteUseCases.getNote(noteId)?.also { note ->
          currentNoteId = note.id
          state = state.copy(
            title = state.title.copy(text = note.title, isHintVisible = false),
            content = state.content.copy(text = note.content, isHintVisible = false),
            color = note.color
          )
        }
      }
    }
  }

  fun onEvent(event: AddEditNoteEvent) {
    when (event) {
      is AddEditNoteEvent.ChangeColor -> {
        state = state.copy(color = event.color)
      }

      is AddEditNoteEvent.ChangeContentFocus -> {
        state = state.copy(
          content = state.content.copy(
            isHintVisible = !event.focusState.isFocused && state.content.text.isBlank()
          )
        )
      }

      is AddEditNoteEvent.ChangeTitleFocus -> {
        state = state.copy(
          title = state.title.copy(
            isHintVisible = !event.focusState.isFocused && state.title.text.isBlank()
          )
        )
      }

      is AddEditNoteEvent.EnteredContent -> {
        state = state.copy(
          content = state.content.copy(
            text = event.value
          )
        )
      }

      is AddEditNoteEvent.EnteredTitle -> {
        state = state.copy(
          title = state.title.copy(
            text = event.value
          )
        )
      }

      is AddEditNoteEvent.SaveNote -> {
        viewModelScope.launch {
          try {
            noteUseCases.addNote(
              Note(
                title = state.title.text,
                content = state.content.text,
                timestamp = System.currentTimeMillis(),
                color = state.color,
                id = currentNoteId
              )
            )
            _eventFlow.emit(UiEvent.SaveNote)
          } catch (e: InvalidNoteException) {
            _eventFlow.emit(
              UiEvent.ShowSnackbar(
                message = e.message ?: "Unknown error"
              )
            )
          }
        }
      }
    }
  }

  sealed class UiEvent {
    data class ShowSnackbar(val message: String) : UiEvent()
    object SaveNote : UiEvent()
  }
}