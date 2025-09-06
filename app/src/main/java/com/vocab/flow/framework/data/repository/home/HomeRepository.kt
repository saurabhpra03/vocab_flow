package com.vocab.flow.framework.data.repository.home

import com.vocab.flow.framework.data.model.Verb
import com.vocab.flow.framework.database.VerbEntity
import com.vocab.flow.presentation.utils.Resources

interface HomeRepository {
    suspend fun addVerb(items: List<VerbEntity>)
    suspend fun getDailyWords(): Resources<List<Verb>>
}