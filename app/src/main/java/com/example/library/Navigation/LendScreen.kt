package com.example.library.Navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import LibraryViewModel
import android.annotation.SuppressLint
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController

@RequiresApi(Build.VERSION_CODES.O)
@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun LendScreenPreview(){
    LendScreen(
        nav= rememberNavController(),
        viewModel=LibraryViewModel()
    )
}
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun LendScreen(nav: NavController, viewModel: LibraryViewModel){
    var bookId by remember { mutableStateOf("") }
    var userId by remember{mutableStateOf("")}
    var message by remember{mutableStateOf("")}
    Column(
        modifier = Modifier.padding(16.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ){
        Text("Lend Book", style= MaterialTheme.typography.headlineSmall)
        OutlinedTextField(
            value = bookId,
            onValueChange = { bookId = it },
            label = { Text("Book Id") }
        )

        OutlinedTextField(
            value = userId,
            onValueChange = { userId = it },
            label = { Text("User ID") }
        )
        Button(onClick = {
            message=viewModel.lendBook(bookId.toInt(),userId.toInt()).toString()
        }) {Text("Lend") }
        Text(message)
        Button(onClick = { nav.popBackStack() }) {
            Text("Back")
        }
    }
}