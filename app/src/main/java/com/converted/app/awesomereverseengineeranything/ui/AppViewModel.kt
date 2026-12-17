package com.converted.app.awesomereverseengineeranything.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

data class ReaCase(
    val title: String,
    val appName: String,
    val tag: String,
    val description: String
)

class AppViewModel : ViewModel() {
    var searchQuery by mutableStateOf("")
        private set

    var selectedFilter by mutableStateOf("All")
        private set

    val cases = listOf(
        ReaCase("DX-Ball Remake", "DX-Ball", "REA", "Used REA agent to fully reverse engineer and rebuild the classic game."),
        ReaCase("PhotoCraft Modern", "PhotoCraft", "Rebuild", "AI-assisted rewrite with modern Jetpack Compose & Kotlin architecture."),
        ReaCase("Apple TV Remote Linux", "Apple TV Remote", "Claim", "Claimed usage of AI agents for protocol reversing."),
        ReaCase("Universal Modder", "Universal Modder", "AI-RE", "Analyzed binaries using automated Python scripts.")
    )

    val filteredCases:
        List<ReaCase>
        get() {
            return cases.filter {
                (selectedFilter == "All" || it.tag == selectedFilter) &&
                (it.title.contains(searchQuery, ignoreCase = true) ||
                 it.appName.contains(searchQuery, ignoreCase = true))
            }
        }

    fun onSearchQueryChanged(query: String) {
        searchQuery = query
    }

    fun onFilterSelected(filter: String) {
        selectedFilter = filter
    }
}