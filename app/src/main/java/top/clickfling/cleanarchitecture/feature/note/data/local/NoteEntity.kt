package top.clickfling.cleanarchitecture.feature.note.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import top.clickfling.cleanarchitecture.feature.note.domain.model.Note

@Entity
data class NoteEntity(
  val title: String,
  val content: String,
  val timestamp: Long,
  val color: Int,
  @PrimaryKey val id: Int? = null
)