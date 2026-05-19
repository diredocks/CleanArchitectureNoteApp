package top.clickfling.cleanarchitecture.feature.note.domain.useCase

data class NoteUseCases(
  val getNote: GetNote,
  val getNotes: GetNotes,
  val addNote: AddNote,
  val deleteNote: DeleteNote
)