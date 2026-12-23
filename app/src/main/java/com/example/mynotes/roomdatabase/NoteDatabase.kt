package com.example.mynotes.roomdatabase

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(entities = [Note::class], version = 1, exportSchema = false)
abstract class NoteDatabase: RoomDatabase() {

    abstract val noteDao: NoteDao

    companion object {

        @Volatile private var INSTANCE: NoteDatabase? = null

        fun getInstance(context: Context): NoteDatabase = INSTANCE ?: synchronized(this) {

            Room.databaseBuilder(context.applicationContext,
                NoteDatabase::class.java, "notes.db").addMigrations(MIGRATION_1_2).build().also {INSTANCE = it}
        }
    }
}

// IF WE ADD ANOTHER TABLE THE THE VERSION WILL CHANGE AND WE NEED TO MIGRATION THE DATABASE HERE THE OLD DATA WILL BE SAFE

val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE IF NOT EXISTS `categories` (" +
                    "`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                    "`name` TEXT NOT NULL)"
        )
    }
}