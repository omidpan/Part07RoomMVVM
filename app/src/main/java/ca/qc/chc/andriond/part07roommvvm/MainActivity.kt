package ca.qc.chc.andriond.part07roommvvm
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import ca.qc.chc.andriond.part07roommvvm.model.Note
import ca.qc.chc.andriond.part07roommvvm.ui.screen.NoteScreen
import ca.qc.chc.andriond.part07roommvvm.ui.theme.Part07RoomMVVMTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val notes = remember { mutableStateListOf<Note>() }

            Part07RoomMVVMTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NoteScreen(
                        modifier = Modifier.padding(innerPadding),
                        notes = notes,
                        onAddNote = { note -> notes.add(note) },
                        onRemoveNote = { note -> notes.remove(note) },
                        onUpdateNote = { updatedNote ->
                            val index = notes.indexOfFirst { it.id == updatedNote.id }
                            if (index != -1) {
                                notes[index] = updatedNote
                            }
                        }
                    )
                }
            }
        }
    }
}
