package com.vocab.flow.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.vocab.flow.framework.database.MyAppDB
import com.vocab.flow.framework.database.VerbDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
class DBModule {

    @Provides
    fun provideMyAppDB(@ApplicationContext context: Context): MyAppDB = Room.databaseBuilder(
        context,
        MyAppDB::class.java,
        "myapp.db"
    )
        .setJournalMode(RoomDatabase.JournalMode.TRUNCATE)
        .fallbackToDestructiveMigration()
        .build()

    @Provides
    fun provideVerbDao(db: MyAppDB): VerbDao = db.verbDao()

}