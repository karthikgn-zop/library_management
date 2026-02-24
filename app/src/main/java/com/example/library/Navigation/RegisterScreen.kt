package com.example.library.Navigation
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.navigation.NavController
import LibraryViewModel
import android.annotation.SuppressLint
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController

@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun RegisterScreenPreview(){
    RegisterScreen(
        nav = rememberNavController(),
        viewModel=LibraryViewModel()
    )
}
@Composable
fun RegisterScreen(nav: NavController, viewModel: LibraryViewModel) {

    var id by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.padding(16.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {

        Text("Register User", style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(
            value = id,
            onValueChange = { id = it },
            label = { Text("User ID") }
        )

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") }
        )

        Button(onClick = {
            message = viewModel.registerUser(id.toInt(), name)
        }) {
            Text("Register")
        }

        Text(message)

        Button(onClick = { nav.popBackStack() }) {
            Text("Back")
        }
    }
}