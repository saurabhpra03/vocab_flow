package com.vocab.flow.presentation.utils

import android.icu.util.Calendar
import android.util.Log
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.vocab.flow.framework.data.model.Verb
import java.text.SimpleDateFormat
import java.util.Locale

object Const {

    private val TAG = Const::class.java.simpleName

    fun parseVerbs(value: String): List<Verb> = try {
        val cleanJson = value
            .replace(Regex("```json|```"), "")
            .trim()

        val listType = object : TypeToken<List<Verb>>() {}.type
        Gson().fromJson(cleanJson, listType)
    } catch (e: Exception) {
        Log.d(TAG, "parseVerbs, exception: ${e.message}")
        emptyList()
    }

    fun getCurrentDate(): String{
        val currentDate = Calendar.getInstance().time
        val formatter = SimpleDateFormat("dd-MMM-yyyy", Locale.getDefault())
        return formatter.format(currentDate)
    }

    fun String.capitalizeFirstLetter() = this.lowercase().replaceFirstChar {
        if (it.isLowerCase()) it.titlecase() else it.toString()
    }
}