package com.vocab.flow.framework.database

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "verbs",
    indices = [Index(
        value = ["word"],
        unique = true
    )]
)
data class VerbEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val word: String,
    val gujarati: String,
    val v1: String,
    val v2: String,
    val v3: String,
    val v4: String,
)