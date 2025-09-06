package com.vocab.flow.framework.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [VerbEntity::class],
    version = 1
)
abstract class MyAppDB : RoomDatabase() {

    abstract fun verbDao(): VerbDao
}