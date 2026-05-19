package top.clickfling.cleanarchitecture.feature.note.domain.util

enum class OrderType {
  Ascending,
  Descending
}

enum class OrderField {
  Title,
  Date,
  Color
}

data class NoteOrder(
  val field: OrderField = OrderField.Date,
  val type: OrderType = OrderType.Descending
)