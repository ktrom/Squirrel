package com.squirreled.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.items
import com.squirreled.app.domain.model.Location
import com.squirreled.app.ui.components.AddLocationDialog
import com.squirreled.app.ui.viewmodel.LocationViewModel

@Composable
fun LocationListScreen(viewModel: LocationViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { showDialog = true },
                icon = { Text("+") },
                text = { Text("Add Location") }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            LazyColumn {
                items(uiState.locations) { location ->
                    Card(modifier = Modifier.padding(8.dp)) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(location.name)
                            Row {
                                TextButton(onClick = {
                                    viewModel.updateLocation(location)
                                }) {
                                    Text("Update")
                                }
                                TextButton(onClick = {
                                    viewModel.deleteLocation(location)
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
            AddLocationDialog(
                onDismiss = { showDialog = false },
                onConfirm = { name ->
                    viewModel.addLocation(name)
                    showDialog = false
                }
            )
        }
    }
}
