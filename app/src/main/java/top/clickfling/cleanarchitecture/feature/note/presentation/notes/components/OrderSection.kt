package top.clickfling.cleanarchitecture.feature.note.presentation.notes.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import top.clickfling.cleanarchitecture.feature.note.domain.util.NoteOrder
import top.clickfling.cleanarchitecture.feature.note.domain.util.OrderField
import top.clickfling.cleanarchitecture.feature.note.domain.util.OrderType

@Composable
fun OrderSection(
  noteOrder: NoteOrder = NoteOrder(),
  onOrderChange: (noteOrder: NoteOrder) -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(
    modifier = modifier
  ) {
    Row(
      modifier = Modifier.fillMaxWidth()
    ) {
      DefaultRadioButton(
        text = "Title",
        selected = noteOrder.field === OrderField.Title,
        onSelect = { onOrderChange(NoteOrder(OrderField.Title, noteOrder.type)) },
      )
      Spacer(modifier = Modifier.width(8.dp))
      DefaultRadioButton(
        text = "Date",
        selected = noteOrder.field === OrderField.Date,
        onSelect = { onOrderChange(NoteOrder(OrderField.Date, noteOrder.type)) },
      )
      Spacer(modifier = Modifier.width(8.dp))
      DefaultRadioButton(
        text = "Color",
        selected = noteOrder.field === OrderField.Color,
        onSelect = { onOrderChange(NoteOrder(OrderField.Color, noteOrder.type)) },
      )
    }
    Row(
      modifier = Modifier.fillMaxWidth()
    ) {
      DefaultRadioButton(
        text = "Descending",
        selected = noteOrder.type === OrderType.Descending,
        onSelect = { onOrderChange(NoteOrder(noteOrder.field, OrderType.Descending)) },
      )
      Spacer(modifier = Modifier.width(8.dp))
      DefaultRadioButton(
        text = "Ascending",
        selected = noteOrder.type === OrderType.Ascending,
        onSelect = { onOrderChange(NoteOrder(noteOrder.field, OrderType.Ascending)) },
      )
    }
  }
}