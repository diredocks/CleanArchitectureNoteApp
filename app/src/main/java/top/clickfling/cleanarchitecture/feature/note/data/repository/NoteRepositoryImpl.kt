package top.clickfling.cleanarchitecture.feature.note.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import top.clickfling.cleanarchitecture.feature.note.data.local.NoteDao
import top.clickfling.cleanarchitecture.feature.note.data.local.toDomain
import top.clickfling.cleanarchitecture.feature.note.data.local.toEntity
import top.clickfling.cleanarchitecture.feature.note.domain.model.Note
import top.clickfling.cleanarchitecture.feature.note.domain.repository.NoteRepository

class NoteRepositoryImpl(
  private val dao: NoteDao
): NoteRepository {
  override fun getNotes(): Flow<List<Note>> {
    return dao.getNotes().map { entities -> entities.map { it.toDomain() } }
  }

  override suspend fun getNoteById(id: Int): Note? {
    return dao.getNoteByID(id)?.toDomain()
  }

  override suspend fun insertNote(note: Note) {
    dao.insertNote(note.toEntity())
  }

  override suspend fun deleteNote(note: Note) {
    dao.deleteNode(note.toEntity())
  }
}