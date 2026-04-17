package ca.qc.chc.andriond.part07roommvvm.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import ca.qc.chc.andriond.part07roommvvm.data.local.converter.UUIDConverter
import ca.qc.chc.andriond.part07roommvvm.model.Note

@Database(
    entities = [ Note ::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(UUIDConverter::class)
abstract class NoteDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao
}