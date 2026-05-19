package top.clickfling.cleanarchitecture.feature.note.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import dagger.hilt.android.AndroidEntryPoint
import top.clickfling.cleanarchitecture.feature.note.presentation.addEditNote.AddEditNoteScreen
import top.clickfling.cleanarchitecture.feature.note.presentation.notes.NotesScreen
import top.clickfling.cleanarchitecture.feature.note.presentation.util.Screen
import top.clickfling.cleanarchitecture.ui.theme.CleanArchitectureTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      CleanArchitectureTheme {
        Surface(
          color = MaterialTheme.colorScheme.background,
        ) {
          val navController = rememberNavController()
          NavHost(
            navController = navController,
            startDestination = Screen.NotesScreen.route
          ) {
            composable(route = Screen.NotesScreen.route) {
              NotesScreen(navController = navController)
            }

            composable(
              route = Screen.AddEditeNoteScreen.route +
                  "?noteId={noteId}",
              arguments = listOf(
                navArgument(name = "noteId") {
                  type = NavType.IntType
                  defaultValue = -1
                }
              )
            ) {
              AddEditNoteScreen(
                navController = navController
              )
            }
          }
        }
      }
    }
  }
}