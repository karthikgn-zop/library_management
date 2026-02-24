package com.example.library.Navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import LibraryViewModel
import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController

@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun StatisticsScreenPreview(){
    StatisticsScreen(
        nav = rememberNavController(),
        viewModel=LibraryViewModel()
    )
}
@Composable
fun StatisticsScreen(nav: NavController,viewModel: LibraryViewModel){
    val stats=viewModel.getStatistics()
    Column(
        modifier = Modifier.padding(16.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ){
        Text("Library Statistics",style= MaterialTheme.typography.headlineMedium)
        Text(stats, style = MaterialTheme.typography.headlineSmall)
        Button(onClick = { nav.popBackStack() }) {
            Text("Back")
        }
    }
}