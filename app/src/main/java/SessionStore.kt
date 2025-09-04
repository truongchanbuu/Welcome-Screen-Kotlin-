package com.example.kosherstoreappwelcomescreen

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

val Context.sessionDataStore by preferencesDataStore(name = "session_prefs")

object SessionStore {
    private val KEY_LOGGED_IN = booleanPreferencesKey("is_logged_in")

    private fun isLoggedInFlow(context: Context): Flow<Boolean> =
        context.sessionDataStore.data.map { prefs -> prefs[KEY_LOGGED_IN] ?: false }

    suspend fun isLoggedIn(context: Context): Boolean =
        isLoggedInFlow(context).first()

    suspend fun setLoggedIn(context: Context, value: Boolean) {
        context.sessionDataStore.edit { prefs -> prefs[KEY_LOGGED_IN] = value }
    }

    suspend fun clear(context: Context) {
        context.sessionDataStore.edit { it.clear() }
    }
}
