package top.clickfling.cleanarchitecture.feature.note.domain.useCase

import top.clickfling.cleanarchitecture.feature.note.domain.model.Note
import top.clickfling.cleanarchitecture.feature.note.domain.repository.NoteRepository

class GetNote(
  private val repository: NoteRepository
) {
  suspend operator fun invoke(id: Int): Note? {
    return repository.getNoteById(id)
  }
}