package com.vocab.flow.framework.data.repository.history

import androidx.paging.PagingData
import com.vocab.flow.framework.database.VerbEntity
import com.vocab.flow.presentation.utils.Resources
import kotlinx.coroutines.flow.Flow

interface HistoryRepository {
     fun getVerbs(): Flow<PagingData<VerbEntity>>
     suspend fun searchVerb(search: String): Resources<List<VerbEntity>>
}