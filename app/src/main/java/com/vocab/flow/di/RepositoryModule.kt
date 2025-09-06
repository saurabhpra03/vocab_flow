package com.vocab.flow.di

import android.content.Context
import com.google.ai.client.generativeai.GenerativeModel
import com.vocab.flow.framework.data.repository.history.HistoryRepository
import com.vocab.flow.framework.data.repository.history.HistoryRepositoryImpl
import com.vocab.flow.framework.data.repository.home.HomeRepository
import com.vocab.flow.framework.data.repository.home.HomeRepositoryImpl
import com.vocab.flow.framework.database.VerbDao
import com.vocab.flow.presentation.utils.SharedPref
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
class RepositoryModule {

    @Provides
    fun provideHomeRepository(
        @ApplicationContext context: Context,
        geminiModel: GenerativeModel,
        dao: VerbDao,
        sharedPref: SharedPref
    ): HomeRepository = HomeRepositoryImpl(context, geminiModel, dao, sharedPref)

    @Provides
    fun provideHistoryRepository(
        @ApplicationContext context: Context,
        dao: VerbDao
    ): HistoryRepository = HistoryRepositoryImpl(context, dao)

}