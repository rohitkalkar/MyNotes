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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.navigation.NavHostController
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.mynotes.viewmodels.NotesViewModel

@Composable
fun AddNoteScreen(navController: NavHostController, viewModel: NotesViewModel) {

    var title by rememberSaveable(){
        mutableStateOf("")
    }
    var content by rememberSaveable(){
        mutableStateOf("")
    }
    Column(
        modifier = Modifier.fillMaxSize()
            .padding(16.dp)
            .imePadding() // this moves the content up when keyboard is open
            .background( MaterialTheme.colorScheme.background),
        verticalArrangement = Arrangement.spacedBy(12.dp),// this will add 12dp space between the child items


    ) {
        Text(
            text = "New Note",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        OutlinedTextField(
            value = title,
            onValueChange = {title = it},
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        OutlinedTextField(
            value = content,
            onValueChange = {content = it},
            label = { Text("Content") },
            modifier = Modifier.fillMaxWidth(),

        )

        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.Bottom

        ) {
            TextButton(onClick = { navController.popBackStack() }) {
                Text("Cancel")
            }
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = {
                    viewModel.addNote(title, content)
                    navController.popBackStack()
                },
                enabled = title.isNotBlank()
            ) {
                Text("Save")
            }
        }

    }

}

