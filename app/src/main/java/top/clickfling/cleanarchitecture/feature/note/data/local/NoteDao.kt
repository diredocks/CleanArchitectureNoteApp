package top.clickfling.cleanarchitecture.feature.note.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {
  @Query("SELECT * FROM noteentity")
  fun getNotes(): Flow<List<NoteEntity>>

  @Query("SELECT * FROM noteentity WHERE id = :id")
  suspend fun getNoteByID(id: Int): NoteEntity?

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertNote(noteEntity: NoteEntity)

  @Delete
  suspend fun deleteNode(noteEntity: NoteEntity)
}