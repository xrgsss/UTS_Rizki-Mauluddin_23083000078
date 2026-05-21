package com.example.rasanusantara.ui.components

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import com.example.rasanusantara.navigation.Routes

private data class BottomNavItem(
    val route: String,
    val label: String,
    val icon: String
)

@Composable
fun BottomBar(
    navController: NavHostController,
    currentRoute: String?
) {
    val items = listOf(
        BottomNavItem(Routes.HOME, "Home", "\uD83C\uDFE0"),
        BottomNavItem(Routes.MENU, "Menu", "\uD83C\uDF7D\uFE0F"),
        BottomNavItem(Routes.PROFILE, "Profil", "\uD83C\uDFEA")
    )

    NavigationBar {
        items.forEach { item ->
            NavigationBarItem(
                selected = currentRoute == item.route,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = {
                    Text(text = item.icon)
                },
                label = {
                    Text(text = item.label)
                }
            )
        }
    }
}
