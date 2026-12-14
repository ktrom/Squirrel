package com.squirreled.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.items
import com.squirreled.app.domain.model.Box
import com.squirreled.app.ui.components.AddBoxDialog
import com.squirreled.app.ui.viewmodel.BoxViewModel

@Composable
fun BoxListScreen(viewModel: BoxViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { showDialog = true },
                icon = { Text("+") },
                text = { Text("Add Box") }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            LazyColumn {
                items(uiState.boxes) { box ->
                    Card(modifier = Modifier.padding(8.dp)) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(box.name)
                            Row {
                                TextButton(onClick = {
                                    viewModel.updateBox(box)
                                }) {
                                    Text("Update")
                                }
                                TextButton(onClick = {
                                    viewModel.deleteBox(box)
                                }) {
                                    Text("Delete")
                                }
                            }
                        }
                    }
                }
            }
        }

        if (showDialog) {
            AddBoxDialog(
                onDismiss = { showDialog = false },
                onConfirm = { name, locationId ->
                    viewModel.addBox(name, locationId)
                    showDialog = false
                }
            )
        }
    }
}
