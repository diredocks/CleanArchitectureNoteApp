package top.clickfling.cleanarchitecture.feature.note.data.local

import top.clickfling.cleanarchitecture.feature.note.domain.model.Note

fun NoteEntity.toDomain(): Note {
  return Note(
    title = title,
    content = content,
    timestamp = timestamp,
    color = color,
    id = id
  )
}

fun Note.toEntity(): NoteEntity {
  return NoteEntity(
    title = title,
    content = content,
    timestamp = timestamp,
    color = color,
    id = id
  )
}