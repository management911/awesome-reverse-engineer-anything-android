package com.converted.app.awesomereverseengineeranything.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class ReversibleCase(
    val appName: String,
    val tag: String,
    val description: String,
    val status: String
)

data class UiState(
    val searchQuery: String = "",
    val selectedTag: String = "ALL",
    val isChinese: Boolean = false,
    val cases: List<ReversibleCase> = listOf(
        ReversibleCase("DX-Ball", "REA", "Classic breakout game reverse-engineered and rebuilt with AI agents using REA.", "Verified REA"),
        ReversibleCase("Universal Modder", "AI-RE", "Modding toolkit generated and maintained via LLM agents.", "Checked"),
        ReversibleCase("PhotoCraft", "Rebuild", "Photo editing suite recreated from scratch.", "Rebuilt"),
        ReversibleCase("Apple TV Remote", "Claim", "Linux remote control replacement claimed to use AI assistance.", "Unverified")
    ),
    val filteredCases: List<ReversibleCase> = cases
)

class AppViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    fun updateSearchQuery(query: String) {
        _uiState.update { state ->
            val newQuery = query
            val filtered = filterList(state.cases, newQuery, state.selectedTag)
            state.copy(searchQuery = newQuery, filteredCases = filtered)
        }
    }

    fun filterByTag(tag: String) {
        _uiState.update { state ->
            val filtered = filterList(state.cases, state.searchQuery, tag)
            state.copy(selectedTag = tag, filteredCases = filtered)
        }
    }

    fun toggleLanguage() {
        _uiState.update { state ->
            state.copy(isChinese = !state.isChinese)
        }
    }

    private fun filterList(cases: List<ReversibleCase>, query: String, tag: String): List<ReversibleCase> {
        return cases.filter {
            val matchesQuery = it.appName.contains(query, ignoreCase = true) || it.description.contains(query, ignoreCase = true)
            val matchesTag = tag == "ALL" || it.tag == tag
            matchesQuery && matchesTag
        }
    }
}