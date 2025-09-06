package com.vocab.flow.presentation.utils

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import androidx.core.content.edit
import com.vocab.flow.framework.data.model.Verb
import com.vocab.flow.presentation.utils.Const.parseVerbs
import javax.inject.Inject

class SharedPref @Inject constructor(
    @param:ApplicationContext private val context: Context
) {
    private val PREF_NAME = "myappPref"
    private val KEY_NO_OF_DAYS = "no_of_days"
    private val KEY_TODAY_DATE = "today_date"
    private val KEY_TODAY_WORDS = "today_words"

    fun saveNoOfDays(day: Int) = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE).edit {
        putInt(KEY_NO_OF_DAYS, day)
    }

    fun getNoOfDays(): Int{
        val pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return pref.getInt(KEY_NO_OF_DAYS, 0) + 1
    }

    fun saveTodayDate(date: String) = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE).edit {
        putString(KEY_TODAY_DATE, date)
    }

    fun getTodayDate(): String {
        val pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return pref.getString(KEY_TODAY_DATE, "") ?: ""
    }

    fun saveDailyWord(words: String) = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE).edit {
        putString(KEY_TODAY_WORDS, words)
    }

    fun getDailyWords(): List<Verb> {
        val pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val json = pref.getString(KEY_TODAY_WORDS, "[]") ?: "[]"
        val list = parseVerbs(json)
        return list
    }

}