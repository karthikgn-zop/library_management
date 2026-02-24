package com.example.library.Navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import LibraryViewModel
import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Button
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.library.model.Book
@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun BookScreenPreview(){
    BooksScreen(
        nav= rememberNavController(),
        viewModel=LibraryViewModel()
    )

}
@Composable
fun BooksScreen(nav: NavController,viewModel: LibraryViewModel){
    val books=viewModel.getBooks()
    Column(
        modifier = Modifier.padding(16.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ){
        Text("All Books", style = MaterialTheme.typography.headlineSmall)
        books.forEach { book ->

            val status = if (book.getAvailability()) {
                "Available"
            } else {
                "Borrowed by ${book.getBorrowedBy()?.getName()}"
            }

            Text(
                text = "ID: ${book.getBookId()}, Title: ${book.getTitle()}, Status: $status",
                style = MaterialTheme.typography.bodyLarge
            )
        }
        Button(onClick = { nav.popBackStack() }) {
            Text("Back")
        }
    }
}