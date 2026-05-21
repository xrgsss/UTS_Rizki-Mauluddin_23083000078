package com.example.rasanusantara

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.rasanusantara.data.RestaurantPreferences
import com.example.rasanusantara.navigation.AppNavGraph
import com.example.rasanusantara.ui.theme.RasaNusantaraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val context = LocalContext.current
            val restaurantPreferences = remember {
                RestaurantPreferences(context.applicationContext)
            }

            var darkMode by remember {
                mutableStateOf(restaurantPreferences.isDarkMode())
            }
            var profileRefreshKey by remember {
                mutableStateOf(0)
            }

            RasaNusantaraTheme(darkTheme = darkMode) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavGraph(
                        restaurantPreferences = restaurantPreferences,
                        isDarkMode = darkMode,
                        onDarkModeChange = { enabled ->
                            restaurantPreferences.saveDarkMode(enabled)
                            darkMode = enabled
                        },
                        profileRefreshKey = profileRefreshKey,
                        onProfileUpdated = {
                            profileRefreshKey += 1
                        }
                    )
                }
            }
        }
    }
}
