package com.squirreled.app.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.squirreled.app.domain.model.Box

@Composable
fun AddBoxDialog(
    onDismiss: () -> Unit,
    onConfirm: (String, Long) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var locationId by remember { mutableStateOf(0L) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Box") },
        text = {
            Column {
                TextField(value = name, onValueChange = { name = it }, label = { Text("Box Name") })
                TextField(value = locationId.toString(), onValueChange = { locationId = it.toLongOrNull() ?: 0L }, label = { Text("Location ID") })
            }
        },
        confirmButton = {
            Button(onClick = { onConfirm(name, locationId) }) {
                Text("Add")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
