package com.converted.app.awesomereverseengineeranything.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScreen(viewModel: AppViewModel = androidx.lifecycle.viewmodel.compose.viewModel()) {
    val searchQuery by viewModel.searchQuery.collectAsState()
    val filteredCases = viewModel.filteredCases.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Awesome REA Cases") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.onSearchQueryChanged(it) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Search cases or apps...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null)
                 },
                singleLine = true
            );
            Spacer(modifier = Modifier.height(16.dp));
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(filteredCases.value) { caseItem ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        elevation = CardDefaults.cardElevation(2.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = caseItem.title, style = MaterialTheme.typography.titleMedium);
                            Spacer(modifier = Modifier.height(4.dp));
                            Text(text = "App: ${caseItem.appName}", style = MaterialTheme.typography.bodyMedium);
                            Spacer(modifier = Modifier.height(8.dp));
                            AssistChip(
                                onClick = { },
                                label = { Text(caseItem.tag) }
                            )
                        }
                    }
                }
            }
        }
    }
}