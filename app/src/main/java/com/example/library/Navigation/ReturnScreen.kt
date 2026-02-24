package com.example.library.Navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import LibraryViewModel
import android.annotation.SuppressLint
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController

@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun ReturnScreenPreview(){
    ReturnScreen(
        nav=rememberNavController(),
        viewModel=LibraryViewModel()
    )
}


@Composable
fun ReturnScreen(nav: NavController, viewModel: LibraryViewModel) {

    var bookId by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,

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
            })
        }) {
            Text("Return")
        }

        Text(message)

        Button(onClick = { nav.popBackStack() }) {
            Text("Back")
        }
    }
}