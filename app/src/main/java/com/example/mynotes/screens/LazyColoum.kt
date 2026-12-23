package com.example.mynotes.screens

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.mynotes.roomdatabase.Note
import com.example.mynotes.viewmodels.NotesViewModel

@Composable
fun ListComposable (navController: NavController, viewModel: NotesViewModel,
                    onNotesClick: (Int) -> Unit,
                    modifier: Modifier = Modifier,
                    onDeleteClick:(Note)->Unit

){

    val notes by viewModel.notes.collectAsStateWithLifecycle() // here its converts it into compose state obj
    //it reads by composable function .


    LazyColumn() {

        items( notes,key = { it.id }) {

                item ->

            Column() {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .combinedClickable(onClick = { onNotesClick(item.id) }

                            , onLongClick = {

                                Toast.makeText(navController.context,
                                    "Long Click",
                                    Toast.LENGTH_SHORT).show()

                            }),
                    verticalAlignment = Alignment.CenterVertically

                ) {
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = modifier.padding(16.dp).weight(1f)
                    )



                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = null,
                        modifier = Modifier.padding(16.dp).clickable {

                            onDeleteClick(item)
                        }
                    )

                }
                HorizontalDivider(
                    thickness = 1.dp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f)
                )
            }


        }


    }


}