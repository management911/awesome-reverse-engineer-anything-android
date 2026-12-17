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
    val state by vm.state.collectAsState()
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
            Text(text = "هذا المشروع عبارة عن تحويل لمستودع بايثون يوثق حالات الهندسة العكسية بواسطة الذكاء الاصطناعي (Awesome REA) إلى تطبيق أندرويد تفاعلي باستخدام Jetpack Compose و Material 3 مع دعم كام")
            OutlinedTextField(
                value = state.query,
                onValueChange = vm::updateQuery,
                label = { Text("Add Entry") },
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = { vm.addItem(state.query) },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Add") }
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(state.items) { item ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Text(item, modifier = Modifier.padding(16.dp))
                    }
                }
            }
        }
    }
}
