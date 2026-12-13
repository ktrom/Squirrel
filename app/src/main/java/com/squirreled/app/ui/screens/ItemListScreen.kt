package com.squirreled.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.items
import com.squirreled.app.domain.model.Item
import com.squirreled.app.ui.components.AddItemDialog
import com.squirreled.app.ui.components.ItemCard
import com.squirreled.app.ui.viewmodel.ItemViewModel

@Composable
fun ItemListScreen(viewModel: ItemViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()

    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { showDialog = true },
                icon = { Text("+") },
                text = { Text("Add Item") }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            TextField(
                value = searchQuery,
                onValueChange = { viewModel.onSearchQueryChanged(it) },
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                placeholder = { Text("Search Items") }
            )
            LazyColumn {
                items(uiState.items) { item ->
                    ItemCard(item)
                }
            }
        }

        if (showDialog) {
            AddItemDialog(
                onDismiss = { showDialog = false },
                onConfirm = { name, desc, cat, boxId ->
                    viewModel.addItem(name, desc, cat, boxId)
                    showDialog = false
                }
            )
        }
    }
}
