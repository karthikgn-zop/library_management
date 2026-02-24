package com.example.library.Navigation
import LibraryViewModel
import android.annotation.SuppressLint
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController

@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun MenuScreenPreview(){
    MenuScreen(
        nav = rememberNavController()
    )
}
@Composable
fun MenuScreen(nav: NavController){
    Column(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement=Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
        ){
        Text("Library Menu", style = MaterialTheme.typography.headlineLarge)
        Button(onClick = {nav.navigate("register")}) {Text("Register User") }
        Button(onClick = {nav.navigate("lend")}) {Text("Lend Book") }
        Button(onClick = {nav.navigate("return")}) {Text("Return Book") }
        Button(onClick = {nav.navigate("books")}) {Text("Show Books") }
        Button(onClick = {nav.navigate("overdue")}) {Text("Overdue Book") }
        Button(onClick = {nav.navigate("statistics")}) {Text("Library Statistics") }

    }

}