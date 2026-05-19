package top.clickfling.cleanarchitecture.feature.note.domain.useCase

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import top.clickfling.cleanarchitecture.feature.note.domain.model.Note
import top.clickfling.cleanarchitecture.feature.note.domain.repository.NoteRepository
import top.clickfling.cleanarchitecture.feature.note.domain.util.NoteOrder
import top.clickfling.cleanarchitecture.feature.note.domain.util.OrderField
import top.clickfling.cleanarchitecture.feature.note.domain.util.OrderType

class GetNotes(
  private val repository: NoteRepository
) {
  operator fun invoke(
    noteOrder: NoteOrder = NoteOrder()
  ): Flow<List<Note>> = repository.getNotes().map { notes ->
    val isAsc = noteOrder.type == OrderType.Ascending

    when (noteOrder.field) {
      OrderField.Title -> if (isAsc) notes.sortedBy { it.title.lowercase() } else notes.sortedByDescending { it.title.lowercase() }
      OrderField.Date -> if (isAsc) notes.sortedBy { it.timestamp } else notes.sortedByDescending { it.timestamp }
      OrderField.Color -> if (isAsc) notes.sortedBy { it.color } else notes.sortedByDescending { it.color }
    }
  }
}