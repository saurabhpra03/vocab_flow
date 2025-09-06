package com.vocab.flow.presentation.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.vocab.flow.framework.data.repository.history.HistoryRepository
import com.vocab.flow.framework.database.VerbEntity
import com.vocab.flow.presentation.utils.Resources
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HistoryViewModel @Inject constructor(
    private val repository: HistoryRepository
) : ViewModel() {

    private val _searchHistoryFlow = MutableStateFlow<Resources<List<VerbEntity>>?>(null)
    val searchHistoryFlow: StateFlow<Resources<List<VerbEntity>>?> get() = _searchHistoryFlow

    val items = repository.getVerbs().cachedIn(viewModelScope)

    fun searchVerb(search: String) = viewModelScope.launch{
        _searchHistoryFlow.value = Resources.Loading
        _searchHistoryFlow.value = repository.searchVerb(search)
    }

    fun clearFlow(){
        _searchHistoryFlow.value = null
    }
}