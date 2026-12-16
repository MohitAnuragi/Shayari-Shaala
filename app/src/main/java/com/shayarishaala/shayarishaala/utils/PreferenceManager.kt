package com.shayarishaala.shayarishaala.utils

import android.content.Context
import android.content.SharedPreferences
import java.time.LocalDate

class PreferenceManager(context: Context) {
    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences("kalam_prefs", Context.MODE_PRIVATE)

    companion object {
        /** Free Kalam AI shayaris per day; the single source for every screen and message. */
        const val DAILY_FREE_LIMIT = 5

        private const val GENERATION_COUNT_KEY = "generation_count"
        private const val GENERATION_DATE_KEY = "generation_date"
        private const val FAVORITES_SET_KEY = "favorites_set"
        private const val AI_CONSENT_KEY = "ai_consent"
    }

    /** Whether the user accepted the Kalam AI disclosure; nothing is sent to Gemini before this. */
    fun hasAiConsent(): Boolean = sharedPreferences.getBoolean(AI_CONSENT_KEY, false)

    fun setAiConsent(accepted: Boolean) {
        sharedPreferences.edit().putBoolean(AI_CONSENT_KEY, accepted).apply()
    }

    fun incrementGenerationCount() {
        val today = LocalDate.now().toString()
        val lastDate = sharedPreferences.getString(GENERATION_DATE_KEY, "")

        val count = if (today == lastDate) {
            sharedPreferences.getInt(GENERATION_COUNT_KEY, 0) + 1
        } else {
            1
        }

        sharedPreferences.edit().apply {
            putInt(GENERATION_COUNT_KEY, count)
            putString(GENERATION_DATE_KEY, today)
            apply()
        }
    }

    fun getGenerationCount(): Int {
        val today = LocalDate.now().toString()
        val lastDate = sharedPreferences.getString(GENERATION_DATE_KEY, "")
        return if (today == lastDate) {
            sharedPreferences.getInt(GENERATION_COUNT_KEY, 0)
        } else {
            0
        }
    }

    fun canGenerateShayari(): Boolean {
        return getGenerationCount() < DAILY_FREE_LIMIT
    }

    fun addFavorite(shayari: String) {
        val favorites = getFavorites().toMutableSet()
        favorites.add(shayari)
        sharedPreferences.edit().putStringSet(FAVORITES_SET_KEY, favorites).apply()
    }

    fun removeFavorite(shayari: String) {
        val favorites = getFavorites().toMutableSet()
        favorites.remove(shayari)
        sharedPreferences.edit().putStringSet(FAVORITES_SET_KEY, favorites).apply()
    }

    fun isFavorite(shayari: String): Boolean {
        return getFavorites().contains(shayari)
    }

    fun getFavorites(): Set<String> {
        return sharedPreferences.getStringSet(FAVORITES_SET_KEY, emptySet()) ?: emptySet()
    }
}

