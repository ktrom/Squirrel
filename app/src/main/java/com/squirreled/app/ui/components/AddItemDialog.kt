package com.squirreled.app.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.squirreled.app.domain.model.Box

@Composable
fun AddItemDialog(
    onDismiss: () -> Unit,
    onConfirm: (String, String, String, Long) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var boxId by remember { mutableStateOf(0L) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Item") },
        text = {
            Column {
                TextField(value = name, onValueChange = { name = it }, label = { Text("Item Name") })
                TextField(value = description, onValueChange = { description = it }, label = { Text("Description") })
                TextField(value = category, onValueChange = { category = it }, label = { Text("Category") })
                TextField(value = boxId.toString(), onValueChange = { boxId = it.toLongOrNull() ?: 0L }, label = { Text("Box ID") })
            }
        },
        confirmButton = {
            Button(onClick = { onConfirm(name, description, category, boxId) }) {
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
