package com.vocab.flow.framework.data.repository.history

import android.content.Context
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.vocab.flow.R
import com.vocab.flow.framework.database.VerbDao
import com.vocab.flow.framework.database.VerbEntity
import com.vocab.flow.presentation.utils.Resources
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class HistoryRepositoryImpl @Inject constructor(
    @param:ApplicationContext private val context: Context,
    private val dao: VerbDao
) : HistoryRepository {

    override fun getVerbs(): Flow<PagingData<VerbEntity>> = Pager(
        config = PagingConfig(
            pageSize = 20,
            enablePlaceholders = false
        ),
        pagingSourceFactory = { dao.getVerbs() }
    ).flow

    override suspend fun searchVerb(search: String): Resources<List<VerbEntity>> = withContext(Dispatchers.IO){
        try {
            val response = dao.searchVerbs(search)

            response?.let {
                when{
                    response.isNotEmpty() -> Resources.Success(response)
                    else -> Resources.Failed(context.getString(R.string.no_data_found))
                }
            } ?: run {
                Resources.Failed(context.getString(R.string.no_data_found))
            }
        }catch (e: Exception){
            Resources.Failed(e.message ?: context.getString(R.string.no_data_found))
        }
    }
}