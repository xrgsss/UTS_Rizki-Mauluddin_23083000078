package com.example.rasanusantara.data

import android.content.Context

data class RestaurantProfile(
    val name: String,
    val address: String,
    val description: String,
    val openingHours: String
)

class RestaurantPreferences(context: Context) {
    private val preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun getProfile(): RestaurantProfile {
        return RestaurantProfile(
            name = preferences.getString(KEY_NAME, DEFAULT_NAME) ?: DEFAULT_NAME,
            address = preferences.getString(KEY_ADDRESS, DEFAULT_ADDRESS) ?: DEFAULT_ADDRESS,
            description = preferences.getString(KEY_DESCRIPTION, DEFAULT_DESCRIPTION)
                ?: DEFAULT_DESCRIPTION,
            openingHours = preferences.getString(KEY_OPENING_HOURS, DEFAULT_OPENING_HOURS)
                ?: DEFAULT_OPENING_HOURS
        )
    }

    fun saveProfile(profile: RestaurantProfile) {
        preferences.edit()
            .putString(KEY_NAME, profile.name)
            .putString(KEY_ADDRESS, profile.address)
            .putString(KEY_DESCRIPTION, profile.description)
            .putString(KEY_OPENING_HOURS, profile.openingHours)
            .apply()
    }

    fun isDarkMode(): Boolean {
        return preferences.getBoolean(KEY_DARK_MODE, false)
    }

    fun saveDarkMode(enabled: Boolean) {
        preferences.edit()
            .putBoolean(KEY_DARK_MODE, enabled)
            .apply()
    }

    companion object {
        private const val PREF_NAME = "rasa_nusantara_preferences"
        private const val KEY_NAME = "restaurant_name"
        private const val KEY_ADDRESS = "restaurant_address"
        private const val KEY_DESCRIPTION = "restaurant_description"
        private const val KEY_OPENING_HOURS = "restaurant_opening_hours"
        private const val KEY_DARK_MODE = "dark_mode"

        const val DEFAULT_NAME = "RasaNusantara"
        const val DEFAULT_ADDRESS = "Jl. Merdeka No. 10, Jakarta"
        const val DEFAULT_DESCRIPTION = "Restoran modern dengan cita rasa Nusantara."
        const val DEFAULT_OPENING_HOURS = "10.00 - 22.00"
    }
}
