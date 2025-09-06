package com.vocab.flow.presentation.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vocab.flow.framework.data.repository.home.HomeRepository
import com.vocab.flow.framework.data.model.Verb
import com.vocab.flow.presentation.utils.Resources
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: HomeRepository
) : ViewModel() {

    private val _dailyWords = MutableStateFlow<Resources<List<Verb>>?>(null)
    val dailyWords: StateFlow<Resources<List<Verb>>?> get() = _dailyWords

    init {
        fetchDailyWords()
    }

    private fun fetchDailyWords() {
        viewModelScope.launch(Dispatchers.IO) {
            _dailyWords.value = Resources.Loading
            _dailyWords.value = repository.getDailyWords()
        }
    }

    fun clearDailyWordsFlow() {
        _dailyWords.value = null
    }
}