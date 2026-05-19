package top.clickfling.cleanarchitecture.feature.note.presentation.notes

import top.clickfling.cleanarchitecture.feature.note.domain.model.Note
import top.clickfling.cleanarchitecture.feature.note.domain.util.NoteOrder

sealed class NotesEvent {
  data class Order(val noteOrder: NoteOrder): NotesEvent()
  data class DeleteNode(val note: Note): NotesEvent()
  object RestoreNote: NotesEvent()
  object  ToggleOrderSelection: NotesEvent()
}