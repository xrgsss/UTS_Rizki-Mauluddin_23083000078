package com.example.rasanusantara.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.rasanusantara.data.RestaurantPreferences
import com.example.rasanusantara.ui.components.BottomBar
import com.example.rasanusantara.ui.screens.DetailMenuScreen
import com.example.rasanusantara.ui.screens.EditProfileScreen
import com.example.rasanusantara.ui.screens.HomeScreen
import com.example.rasanusantara.ui.screens.MenuScreen
import com.example.rasanusantara.ui.screens.ProfileScreen

object Routes {
    const val HOME = "home"
    const val MENU = "menu"
    const val PROFILE = "profile"
    const val EDIT_PROFILE = "edit_profile"
    const val DETAIL_PATTERN = "detail_menu/{menuId}"

    fun detailMenu(menuId: String): String = "detail_menu/$menuId"
}

private const val PROFILE_UPDATED_KEY = "profile_updated_at"

@Composable
fun AppNavGraph(
    restaurantPreferences: RestaurantPreferences,
    isDarkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
    profileRefreshKey: Int,
    onProfileUpdated: () -> Unit
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val bottomRoutes = setOf(Routes.HOME, Routes.MENU, Routes.PROFILE)

    Scaffold(
        bottomBar = {
            if (currentRoute in bottomRoutes) {
                BottomBar(
                    navController = navController,
                    currentRoute = currentRoute
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.HOME,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Routes.HOME) {
                HomeScreen(
                    restaurantPreferences = restaurantPreferences,
                    isDarkMode = isDarkMode,
                    onDarkModeChange = onDarkModeChange,
                    profileRefreshKey = profileRefreshKey,
                    onMenuClick = {
                        navController.navigate(Routes.MENU)
                    },
                    onProfileClick = {
                        navController.navigate(Routes.PROFILE)
                    }
                )
            }

            composable(Routes.MENU) {
                MenuScreen(
                    onMenuClick = { menuId ->
                        navController.navigate(Routes.detailMenu(menuId))
                    },
                    onBackHome = {
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.HOME) {
                                inclusive = false
                            }
                            launchSingleTop = true
                        }
                    }
                )
            }

            composable(
                route = Routes.DETAIL_PATTERN,
                arguments = listOf(
                    navArgument("menuId") {
                        type = NavType.StringType
                    }
                )
            ) { backStackEntry ->
                val menuId = backStackEntry.arguments?.getString("menuId").orEmpty()
                DetailMenuScreen(
                    menuId = menuId,
                    onBackMenu = {
                        val popped = navController.popBackStack(Routes.MENU, false)
                        if (!popped) {
                            navController.navigate(Routes.MENU) {
                                launchSingleTop = true
                            }
                        }
                    }
                )
            }

            composable(Routes.PROFILE) { backStackEntry ->
                val profileUpdatedAt by backStackEntry.savedStateHandle
                    .getStateFlow(PROFILE_UPDATED_KEY, 0L)
                    .collectAsState()

                ProfileScreen(
                    restaurantPreferences = restaurantPreferences,
                    isDarkMode = isDarkMode,
                    onDarkModeChange = onDarkModeChange,
                    profileRefreshKey = profileRefreshKey + profileUpdatedAt.hashCode(),
                    onEditClick = {
                        navController.navigate(Routes.EDIT_PROFILE)
                    },
                    onBackHome = {
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.HOME) {
                                inclusive = false
                            }
                            launchSingleTop = true
                        }
                    }
                )
            }

            composable(Routes.EDIT_PROFILE) {
                EditProfileScreen(
                    restaurantPreferences = restaurantPreferences,
                    onSaveSuccess = {
                        onProfileUpdated()
                        navController.previousBackStackEntry?.savedStateHandle?.set(
                            PROFILE_UPDATED_KEY,
                            System.currentTimeMillis()
                        )
                        navController.popBackStack()
                    },
                    onCancel = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}
