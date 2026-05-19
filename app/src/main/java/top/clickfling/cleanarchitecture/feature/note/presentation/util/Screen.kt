package top.clickfling.cleanarchitecture.feature.note.presentation.util

sealed class Screen(val route: String) {
  object NotesScreen: Screen("notes")
  object AddEditeNoteScreen: Screen("add_edit")
}