package com.example.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "hardware_lab_prefs")

data class AppPreferences(
    val activeProfileId: Int = 1,
    val teacherPin: String = "1234",
    val fontScale: Float = 1.0f,
    val glowEffectsEnabled: Boolean = true,
    val hapticsEnabled: Boolean = true,
    val onboardingCompleted: Boolean = false
)

class PreferencesManager(private val context: Context) {
    private object Keys {
        val ACTIVE_PROFILE_ID = intPreferencesKey("active_profile_id")
        val TEACHER_PIN = stringPreferencesKey("teacher_pin")
        val FONT_SCALE = floatPreferencesKey("font_scale")
        val GLOW_EFFECTS = booleanPreferencesKey("glow_effects")
        val HAPTICS_ENABLED = booleanPreferencesKey("haptics_enabled")
        val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
    }

    val preferencesFlow: Flow<AppPreferences> = context.dataStore.data.map { prefs ->
        AppPreferences(
            activeProfileId = prefs[Keys.ACTIVE_PROFILE_ID] ?: 1,
            teacherPin = prefs[Keys.TEACHER_PIN] ?: "1234",
            fontScale = prefs[Keys.FONT_SCALE] ?: 1.0f,
            glowEffectsEnabled = prefs[Keys.GLOW_EFFECTS] ?: true,
            hapticsEnabled = prefs[Keys.HAPTICS_ENABLED] ?: true,
            onboardingCompleted = prefs[Keys.ONBOARDING_COMPLETED] ?: false
        )
    }

    suspend fun setActiveProfileId(id: Int) {
        context.dataStore.edit { it[Keys.ACTIVE_PROFILE_ID] = id }
    }

    suspend fun setTeacherPin(pin: String) {
        context.dataStore.edit { it[Keys.TEACHER_PIN] = pin }
    }

    suspend fun setFontScale(scale: Float) {
        context.dataStore.edit { it[Keys.FONT_SCALE] = scale.coerceIn(0.85f, 1.3f) }
    }

    suspend fun setGlowEffects(enabled: Boolean) {
        context.dataStore.edit { it[Keys.GLOW_EFFECTS] = enabled }
    }

    suspend fun setHapticsEnabled(enabled: Boolean) {
        context.dataStore.edit { it[Keys.HAPTICS_ENABLED] = enabled }
    }

    suspend fun setOnboardingCompleted(completed: Boolean) {
        context.dataStore.edit { it[Keys.ONBOARDING_COMPLETED] = completed }
    }
}
