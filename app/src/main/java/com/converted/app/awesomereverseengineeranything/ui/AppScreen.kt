package com.converted.app.awesomereverseengineeranything.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScreen(appTitle: String = "Awesome REA", vm: AppViewModel = viewModel()) {
    val searchQuery = vm.searchQuery
    val selectedFilter = vm.selectedFilter
    val cases = vm.filteredCases

    Scaffold(
        topBar = { TopAppBar(title = { Text(appTitle) }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = "تطبيق استعراض حالات الهندسة العكسية بواسطة الذكاء الاصطناعي (Awesome REA)")
            OutlinedTextField(
                value = searchQuery,
                onValueChange = vm::onSearchQueryChanged,
                label = { Text("بحث...") },
                modifier = Modifier.fillMaxWidth()
            )
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(cases) { case ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = case.title, style = MaterialTheme.typography.titleMedium)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = "التطبيق: ${case.appName} | الوسم: ${case.tag}", style = MaterialTheme.typography.bodySmall)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(text = case.description, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}