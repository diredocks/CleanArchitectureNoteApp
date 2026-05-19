package top.clickfling.cleanarchitecture.feature.note.domain.model

import top.clickfling.cleanarchitecture.ui.theme.Pink80
import top.clickfling.cleanarchitecture.ui.theme.Purple80

data class Note(
  val title: String,
  val content: String,
  val timestamp: Long,
  val color: Int,
  val id: Int? = null
) {
  companion object {
    val noteColors = listOf(Pink80, Purple80)
  }
}

class InvalidNoteException(message: String): Exception(message)