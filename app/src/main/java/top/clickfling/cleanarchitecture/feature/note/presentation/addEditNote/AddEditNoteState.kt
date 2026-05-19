package top.clickfling.cleanarchitecture.feature.note.presentation.addEditNote

import androidx.compose.ui.graphics.toArgb
import top.clickfling.cleanarchitecture.feature.note.domain.model.Note

data class NoteTextFieldState(
  val text: String = "",
  val hint: String = "",
  val isHintVisible: Boolean = true,
)

data class AddEditNoteState (
  val title: NoteTextFieldState = NoteTextFieldState(hint = "Enter title..."),
  val content: NoteTextFieldState = NoteTextFieldState(hint = "Enter some content..."),
  val color: Int = Note.noteColors.random().toArgb(),
)