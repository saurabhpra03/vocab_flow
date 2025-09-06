package com.vocab.flow.framework.data.repository.home

import android.content.Context
import android.util.Log
import com.google.ai.client.generativeai.GenerativeModel
import com.vocab.flow.R
import com.vocab.flow.framework.data.model.Verb
import com.vocab.flow.framework.database.VerbDao
import com.vocab.flow.framework.database.VerbEntity
import com.vocab.flow.presentation.utils.Const
import com.vocab.flow.presentation.utils.Const.parseVerbs
import com.vocab.flow.presentation.utils.Resources
import com.vocab.flow.presentation.utils.SharedPref
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class HomeRepositoryImpl @Inject constructor(
    @param: ApplicationContext private val context: Context,
    private val geminiModel: GenerativeModel,
    private val dao: VerbDao,
    private val sharedPref: SharedPref
) : HomeRepository {

    private val TAG = HomeRepositoryImpl::class.java.simpleName

    override suspend fun addVerb(items: List<VerbEntity>) {
        withContext(Dispatchers.IO) {
            try {
                val response = dao.addVerb(items)
            } catch (e: Exception) {
                Log.d(TAG, "${e.message}")
            }
        }
    }

    override suspend fun getDailyWords(): Resources<List<Verb>> = withContext(Dispatchers.IO) {
        when {
            sharedPref.getTodayDate() == Const.getCurrentDate() -> {
                val list = sharedPref.getDailyWords()
                Resources.Success(list)
            }

            else -> {
                try {
                    val list = dao.getWords()

                    val days = sharedPref.getNoOfDays() + 1
                    sharedPref.saveNoOfDays(days)


                    val prompt = """
                        You are a vocabulary generator.

    Task:
    Generate EXACTLY 10 UNIQUE English verbs for Day $days (${Const.getCurrentDate()}).
    Each item must include: word, gujarati, v1, v2, v3, v4.

    Rules:
    - Output ONLY valid JSON (no prose, no markdown).
    - All 10 verbs MUST NOT appear in this exclusion list: $list
      (case-insensitive).
    - Prefer everyday/useful verbs not in the exclusion list.
    - v4 must end with "-ing".
    - Gujarati should be the common translation.

    JSON schema (array of 10 objects):
    [
      {"word":"…","gujarati":"…","v1":"…","v2":"…","v3":"…","v4":"…"},
      ...
    ]
                    """.trimIndent()

                    val response = geminiModel.generateContent(prompt)

                    val jsonResponse = response.text ?: "[]"
                    val verbs = parseVerbs(jsonResponse)

                    when {
                        verbs.isEmpty() -> Resources.Failed(context.getString(R.string.something_went_wrong_please_try_again_later))
                        else -> {
                            val list = verbs.map { verb ->
                                VerbEntity(
                                    word = verb.word,
                                    gujarati = verb.gujarati,
                                    v1 = verb.v1,
                                    v2 = verb.v2,
                                    v3 = verb.v3,
                                    v4 = verb.v4
                                )
                            }

                            addVerb(list)

                            sharedPref.saveTodayDate(Const.getCurrentDate())
                            sharedPref.saveDailyWord(
                                jsonResponse
                                    .replace(Regex("```json|```"), "")
                                    .trim()
                            )

                            Resources.Success(verbs)
                        }
                    }
                } catch (e: Exception) {
                    Resources.Failed(
                        e.message
                            ?: context.getString(R.string.something_went_wrong_please_try_again_later)
                    )
                }
            }
        }
    }
}