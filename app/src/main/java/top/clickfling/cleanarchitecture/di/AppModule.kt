package top.clickfling.cleanarchitecture.di

import android.app.Application
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import top.clickfling.cleanarchitecture.feature.note.data.local.NoteDatabase
import top.clickfling.cleanarchitecture.feature.note.data.repository.NoteRepositoryImpl
import top.clickfling.cleanarchitecture.feature.note.domain.repository.NoteRepository
import top.clickfling.cleanarchitecture.feature.note.domain.useCase.AddNote
import top.clickfling.cleanarchitecture.feature.note.domain.useCase.DeleteNote
import top.clickfling.cleanarchitecture.feature.note.domain.useCase.GetNote
import top.clickfling.cleanarchitecture.feature.note.domain.useCase.GetNotes
import top.clickfling.cleanarchitecture.feature.note.domain.useCase.NoteUseCases
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {
  @Provides
  @Singleton
  fun provideNoteDatabase(app: Application): NoteDatabase {
    return Room.databaseBuilder(
      app,
      NoteDatabase::class.java,
      NoteDatabase.DATABASE_NAME
    ).build()
  }

  @Provides
  @Singleton
  fun provideNoteRepository(db: NoteDatabase): NoteRepository {
    return NoteRepositoryImpl(db.noteDao)
  }

  @Provides
  @Singleton
  fun provideNoteUseCases(repository: NoteRepository): NoteUseCases {
    return NoteUseCases(
      getNote = GetNote(repository),
      getNotes = GetNotes(repository),
      addNote = AddNote(repository),
      deleteNote = DeleteNote(repository)
    )
  }
}