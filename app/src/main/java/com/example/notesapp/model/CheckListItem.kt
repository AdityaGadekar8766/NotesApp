package com.example.notesapp.model


import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey


@Entity(
    tableName = "checklist",
    foreignKeys = [
        ForeignKey(
            entity = Note::class,
            parentColumns = ["id"],
            childColumns = ["noteId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)


data class ChecklistItem(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val noteId: Int, // link to Note
    val text: String,
    var isDone: Boolean = false
)
