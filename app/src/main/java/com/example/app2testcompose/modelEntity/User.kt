package com.example.app2testcompose.modelEntity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Users")
data class User(
    @PrimaryKey(autoGenerate = true) val userId: Int = 0,
    @ColumnInfo("name") val name: String,
    @ColumnInfo("hash_pass") val hashPassword: String
)
