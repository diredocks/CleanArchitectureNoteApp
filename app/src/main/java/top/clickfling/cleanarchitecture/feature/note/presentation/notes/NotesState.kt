package top.clickfling.cleanarchitecture.feature.note.presentation.notes

import top.clickfling.cleanarchitecture.feature.note.domain.model.Note
import top.clickfling.cleanarchitecture.feature.note.domain.util.NoteOrder

data class NotesState(
  val notes: List<Note> = emptyList(),
  val noteOrder: NoteOrder = NoteOrder(),
  val isOrderSectionVisible: Boolean = false,
)