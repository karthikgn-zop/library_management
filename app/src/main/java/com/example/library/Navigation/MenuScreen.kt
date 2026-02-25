package com.example.library.Navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Preview(showBackground = true)
@Composable
fun MenuScreenPreview() {
    val navController = rememberNavController()
    MenuScreen(nav = navController)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(nav: NavController) {

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Library Management",
                        style = MaterialTheme.typography.headlineSmall,
                    )
                },
                navigationIcon = {
                    Icon(
                        imageVector = Icons.Default.MenuBook,
                        contentDescription = "Library",
                        modifier = Modifier
                            .padding(start = 12.dp)
                            .size(28.dp)
                    )
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "Settings"
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.secondary,
                    titleContentColor = MaterialTheme.colorScheme.onTertiary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFE3F2FD),
                            Color(0xFFBBDEFB)
                        )
                    )
                )
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                MenuCard(
                    icon = Icons.Default.PersonAdd,
                    title = "Register User"
                ) { nav.navigate("register") }

                MenuCard(
                    icon = Icons.Default.Menu,
                    title = "View Books"
                ) { nav.navigate("books") }

                MenuCard(
                    icon = Icons.Default.LibraryBooks,
                    title = "Lend Book"
                ) { nav.navigate("lend") }

                MenuCard(
                    icon = Icons.Default.KeyboardReturn,
                    title = "Return Book"
                ) { nav.navigate("return") }

                MenuCard(
                    icon = Icons.Default.Warning,
                    title = "Overdue Books"
                ) { nav.navigate("overdue") }

                MenuCard(
                    icon = Icons.Default.BarChart,
                    title = "Statistics"
                ) { nav.navigate("statistics") }
            }
        }
    }
}
@Composable
fun MenuCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {

        Row(
            modifier = Modifier
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = icon,
                contentDescription = title,
                modifier = Modifier.size(32.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

