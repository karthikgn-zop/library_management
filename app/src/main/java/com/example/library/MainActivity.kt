package com.example.library

import LibraryViewModel
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.library.Navigation.BooksScreen
import com.example.library.Navigation.LendScreen
import com.example.library.Navigation.MenuScreen
import com.example.library.Navigation.OverdueScreen
import com.example.library.Navigation.RegisterScreen
import com.example.library.Navigation.ReturnScreen
import com.example.library.Navigation.StatisticsScreen


class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: LibraryViewModel=viewModel()
            val navController= rememberNavController()
            NavHost(navController,startDestination="menu"){
                composable("menu"){
                    MenuScreen(navController)
                }
                composable("register"){
                    RegisterScreen(navController, viewModel)
                }
                composable("statistics"){
                    StatisticsScreen(navController, viewModel)
                }
                composable("overdue"){
                    OverdueScreen(navController, viewModel)
                }
                composable("lend"){
                    LendScreen(navController, viewModel)
                }
                composable("return"){
                    ReturnScreen(navController, viewModel)
                }
                composable("books"){
                    BooksScreen(navController, viewModel)
                }
            }
        }
    }
}

