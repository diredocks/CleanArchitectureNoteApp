package top.clickfling.cleanarchitecture.feature.note.domain.useCase

import top.clickfling.cleanarchitecture.feature.note.domain.model.Note
import top.clickfling.cleanarchitecture.feature.note.domain.repository.NoteRepository

class DeleteNote (
  private val repository: NoteRepository
){
  suspend operator fun invoke(note: Note) {
    repository.deleteNote(note)
  }
}