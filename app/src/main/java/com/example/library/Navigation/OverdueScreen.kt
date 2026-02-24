package com.example.library.Navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.navigation.NavController
import LibraryViewModel
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.ui.Alignment

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun OverdueScreen(nav: NavController,viewModel: LibraryViewModel){
    val Overdue=viewModel.getOverdue()
    Column(
        modifier = Modifier.padding(16.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ){
        Text("Overdue Books",style= MaterialTheme.typography.headlineSmall)
        Text(Overdue)
        Button(onClick = { nav.popBackStack() }) {
            Text("Back")
        }
    }
}