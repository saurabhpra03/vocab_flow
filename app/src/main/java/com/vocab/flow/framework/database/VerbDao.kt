package com.vocab.flow.framework.database

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface VerbDao {

    @Insert
    suspend fun addVerb(items: List<VerbEntity>)

    @Query("SELECT * FROM verbs ORDER BY word ASC")
     fun getVerbs(): PagingSource<Int, VerbEntity>

     @Query("SELECT * FROM verbs WHERE word LIKE :search OR gujarati LIKE :search")
    suspend fun searchVerbs(search: String): List<VerbEntity>?

    @Query("SELECT word FROM verbs")
    suspend fun getWords(): List<String>
}