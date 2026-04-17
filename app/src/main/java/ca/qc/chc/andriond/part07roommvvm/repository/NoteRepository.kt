package ca.qc.chc.andriond.part07roommvvm.repository



import ca.qc.chc.andriond.part07roommvvm.data.local.NoteDao
import ca.qc.chc.andriond.part07roommvvm.model.Note
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class NoteRepository @Inject constructor(private val dao: NoteDao) {
    fun getNotes(): Flow<List<Note>> = dao.getNotes()

    suspend fun addNote(note: Note) = dao.insert(note)

    suspend fun removeNote(note: Note) = dao.delete(note)

    suspend fun updateNote(note: Note) = dao.update(note)
}