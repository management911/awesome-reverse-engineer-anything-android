package com.converted.app.awesomereverseengineeranything.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine

data class ReCase(
    val id: Int,
    val title: String,
    val appName: String,
    val tag: String
)

class AppViewModel : ViewModel() {
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _cases = MutableStateFlow(
        listOf(
            ReCase(1, "DX-Ball AI Clone", "DX-Ball", "REA"),
            ReCase(2, "Universal Modder Rebuild", "Universal Modder", "AI-RE"),
            ReCase(3, "PhotoCraft Reconstruction", "PhotoCraft", "Rebuild"),
            ReCase(4, "Apple TV Remote Linux Client", "Apple TV Remote", "Claim")
        )
    )

    val filteredCases = _searchQuery.combine(_cases) { query, cases ->
        if (query.isBlank()) {
            cases
        } else {
            cases.filter {
                it.title.contains(query, ignoreCase = true) ||
                it.appName.contains(query, ignoreCase = true) ||
                it.tag.contains(query, ignoreCase = true)
            }
        }
    }.stateIn(
        scope = kotlinx.coroutines.CoroutineScope(kotlinx.coroutines.Dispatchers.Default),
        started = kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5000),
        initialValue = _cases.value
    )

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }
}