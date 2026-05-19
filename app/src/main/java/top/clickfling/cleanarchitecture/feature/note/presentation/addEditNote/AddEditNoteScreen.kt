package top.clickfling.cleanarchitecture.feature.note.presentation.addEditNote

import androidx.compose.animation.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import top.clickfling.cleanarchitecture.feature.note.domain.model.Note
import top.clickfling.cleanarchitecture.feature.note.presentation.addEditNote.components.TransparentHintTextField

@Composable
fun AddEditNoteScreen(
  navController: NavController,
  viewModel: AddEditNoteViewModel = hiltViewModel()
) {
  val state = viewModel.state

  val backgroundAnimatable = remember(state.color) {
    Animatable(Color(color = state.color))
  }

  val snackbarHostState = remember { SnackbarHostState() }
  val scope = rememberCoroutineScope()

  LaunchedEffect(key1 = true) {
    viewModel.eventFlow.collectLatest { event ->
      when (event) {
        is AddEditNoteViewModel.UiEvent.SaveNote -> {
          navController.navigateUp()
        }

        is AddEditNoteViewModel.UiEvent.ShowSnackbar -> {
          snackbarHostState.showSnackbar(message = event.message)
        }
      }
    }
  }

  Scaffold(
    floatingActionButton = {
      FloatingActionButton(
        onClick = {
          viewModel.onEvent(AddEditNoteEvent.SaveNote)
        }
      ) {
        Icon(
          imageVector = Icons.Default.Save,
          contentDescription = "Save note"
        )
      }
    },
    snackbarHost = { SnackbarHost(snackbarHostState) },
  ) {
    Column(
      modifier = Modifier
        .padding(it)
        .fillMaxSize()
        .background(backgroundAnimatable.value)
        .padding(16.dp)
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,

      ) {
        Note.noteColors.forEach { color ->
          Box(
            modifier = Modifier
              .size(50.dp)
              .shadow(15.dp, CircleShape)
              .clip(CircleShape)
              .background(color)
              .clickable {
                scope.launch {
                  backgroundAnimatable.animateTo(
                    targetValue = color,
                    animationSpec = tween(durationMillis = 500)
                  )
                }
                viewModel.onEvent(AddEditNoteEvent.ChangeColor(color.toArgb()))
              }
          )
        }
      }
      Spacer(modifier = Modifier.height(16.dp))
      TransparentHintTextField(
        text = state.title.text,
        hint = state.title.hint,
        onValueChange = {
          viewModel.onEvent(AddEditNoteEvent.EnteredTitle(it))
        },
        onFocusChange = {
          viewModel.onEvent(AddEditNoteEvent.ChangeTitleFocus(it))
        },
        isHintVisible = state.title.isHintVisible,
        singleLine = true,
        textStyle = MaterialTheme.typography.headlineMedium
      )
      Spacer(modifier = Modifier.height(16.dp))
      TransparentHintTextField(
        text = state.content.text,
        hint = state.content.hint,
        onValueChange = {
          viewModel.onEvent(AddEditNoteEvent.EnteredContent(it))
        },
        onFocusChange = {
          viewModel.onEvent(AddEditNoteEvent.ChangeContentFocus(it))
        },
        isHintVisible = state.content.isHintVisible,
        singleLine = false,
        textStyle = MaterialTheme.typography.bodyMedium
      )
    }

  }
}