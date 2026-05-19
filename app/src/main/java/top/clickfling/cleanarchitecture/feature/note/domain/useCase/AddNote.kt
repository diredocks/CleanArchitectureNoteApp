package top.clickfling.cleanarchitecture.feature.note.domain.useCase

import top.clickfling.cleanarchitecture.feature.note.domain.model.InvalidNoteException
import top.clickfling.cleanarchitecture.feature.note.domain.model.Note
import top.clickfling.cleanarchitecture.feature.note.domain.repository.NoteRepository

class AddNote(
  private val repository: NoteRepository
) {
  @Throws(InvalidNoteException::class)
  suspend operator fun invoke(note: Note) {
    if (note.title.isBlank()) {
      throw InvalidNoteException("The title of the note can't be empty.")
    }
    if (note.content.isBlank()) {
      throw InvalidNoteException("The content of the note can't be empty.")
    }
    repository.insertNote(note)
  }
}