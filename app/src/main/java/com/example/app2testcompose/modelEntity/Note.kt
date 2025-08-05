package com.example.app2testcompose.modelEntity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "Notes",
    foreignKeys = [
        ForeignKey(
            entity = User::class,
            parentColumns = ["userId"],
            childColumns = ["ownerUserId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Note(
    @PrimaryKey(autoGenerate = true) val noteId: Int = 0,
    @ColumnInfo("title") val title: String,
    @ColumnInfo("content") val content: String? = null,
    @ColumnInfo("priority") val priority: Int = 3,
    @ColumnInfo("ownerUserId") val ownerUserId: Int
)
