package com.squirreled.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.items
import com.squirreled.app.domain.model.Box
import com.squirreled.app.ui.viewmodel.BoxViewModel

@Composable
fun BoxListScreen(viewModel: BoxViewModel) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { /* Trigger Add Box Dialog */ }) {
                Text("+")
            }
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(uiState.boxes) { box ->
                Card(modifier = Modifier.padding(8.dp)) {
                    Text(box.name, modifier = Modifier.padding(16.dp))
                }
            }
        }
    }
}
