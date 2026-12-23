package com.example.mynotes.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.mynotes.roomdatabase.Note
import com.example.mynotes.viewmodels.NotesViewModel

@Composable
fun EditNoteScreen(navController: NavHostController, viewmodel: NotesViewModel, noteId: Int) {

    var note by remember { mutableStateOf<Note?>(null) }
    //launched effect runs a block of code once when something happens, instead of on every recomposition.
    LaunchedEffect(noteId) {
        note = viewmodel.getNoteById(noteId)
    }

    note?.let {

            it -> EditNoteContent(
        note = it,
        {navController.popBackStack()},
        { viewmodel.updateNote(it)
            navController.popBackStack()

        })


    }
}

@Composable
fun EditNoteContent(note: Note, onCancel: () -> Boolean, onSave: (Note) -> Boolean) {
    //mutablstateof create compose state object that holds lettest data and announce it to new subscribers
    //subscriber here is composible function it reads and recompose compose watch it directly
    // and in mutablestateflow its need collectAsStateWithLifecycle() which convert data in compose state
    // and this compose state is watched by composable and recompose
    //now rememberSaveable or remember, remembers the last value and use to draw it on screen after recomposition by
    // mutablestateof
    var title by rememberSaveable{mutableStateOf(note.title)}
    var content by rememberSaveable{mutableStateOf(note.content)}

    val hasChanged = title  != note.title || content != note.content

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
            .imePadding(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Edit Note",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = content,
            onValueChange = { content = it },
            label = { Text("Content") },
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            TextButton(onClick = { onCancel() }) {
                Text("Cancel")
            }
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = { onSave(note.copy(title = title, content = content)) },
                enabled = hasChanged && title.isNotBlank()
            ) {
                Text("Save")
            }
        }
    }
}