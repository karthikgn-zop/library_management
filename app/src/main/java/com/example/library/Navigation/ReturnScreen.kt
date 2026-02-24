package com.example.library.Navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import LibraryViewModel

@Composable
fun ReturnScreen(nav: NavController, viewModel: LibraryViewModel) {

    var bookId by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = "Return Book",
            style = MaterialTheme.typography.headlineSmall
        )

        OutlinedTextField(
            value = bookId,
            onValueChange = { bookId = it },
            label = { Text("Book ID") }
        )

        Button(onClick = {
            val bId = bookId.toIntOrNull()
            message = (if (bId != null) {
                viewModel.returnBook(bId)
            } else {
                "Enter valid Book ID"
            }) as String
        }) {
            Text("Return")
        }

        Text(message)

        Button(onClick = { nav.popBackStack() }) {
            Text("Back")
        }
    }
}