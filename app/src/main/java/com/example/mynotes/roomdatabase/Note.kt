package com.example.mynotes.roomdatabase

import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "notes")
// this class creates your table in database
// also all the parameters are column in database
data class Note(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val content: String,
    val createdAt: Long = System.currentTimeMillis(),



){

}
