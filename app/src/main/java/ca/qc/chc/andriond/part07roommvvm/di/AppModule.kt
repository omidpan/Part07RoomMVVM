package ca.qc.chc.andriond.part07roommvvm.di


import android.content.Context
import androidx.room.Room
import ca.qc.chc.andriond.part07roommvvm.data.local.NoteDao
import ca.qc.chc.andriond.part07roommvvm.data.local.NoteDatabase

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): NoteDatabase =
        Room.databaseBuilder(
            context,
            NoteDatabase::class.java,
            "note_db"
        ).build()

    @Provides
    @Singleton
    fun provideDao(db: NoteDatabase): NoteDao = db.noteDao()
}