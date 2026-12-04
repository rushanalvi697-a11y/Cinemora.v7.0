package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.UserProfileState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.cinemoraDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "cinemora_user_prefs"
)

class UserPreferencesStore(private val context: Context) {
    private object Keys {
        val DISPLAY_NAME = stringPreferencesKey("display_name")
        val HANDLE = stringPreferencesKey("handle")
        val PREFERRED_AUDIO = stringPreferencesKey("preferred_audio")
        val PREFERRED_SUBTITLE = stringPreferencesKey("preferred_subtitle")
        val DATA_SAVER = booleanPreferencesKey("data_saver_enabled")
        val AUTO_PLAY_NEXT = booleanPreferencesKey("auto_play_next")
        val RECENT_SEARCHES = stringPreferencesKey("recent_searches_csv")
    }

    val profileFlow: Flow<UserProfileState> = context.cinemoraDataStore.data.map { prefs ->
        UserProfileState(
            displayName = prefs[Keys.DISPLAY_NAME] ?: "Aarav Sharma",
            handle = prefs[Keys.HANDLE] ?: "@aarav_cinemora",
            preferredAudio = prefs[Keys.PREFERRED_AUDIO] ?: "Hindi",
            preferredSubtitle = prefs[Keys.PREFERRED_SUBTITLE] ?: "English",
            dataSaverEnabled = prefs[Keys.DATA_SAVER] ?: true,
            autoPlayNext = prefs[Keys.AUTO_PLAY_NEXT] ?: true
        )
    }

    val recentSearchesFlow: Flow<List<String>> = context.cinemoraDataStore.data.map { prefs ->
        val raw = prefs[Keys.RECENT_SEARCHES].orEmpty()
        if (raw.isBlank()) {
            listOf("Hindi Dubbed Anime", "Bollywood", "K-Drama", "Dilli Kaal", "Sci-Fi")
        } else {
            raw.split("||").filter { it.isNotBlank() }
        }
    }

    suspend fun updateProfile(
        displayName: String,
        preferredAudio: String,
        preferredSubtitle: String,
        dataSaverEnabled: Boolean,
        autoPlayNext: Boolean
    ) {
        val cleanName = displayName.trim().ifBlank { "Cinemora Viewer" }
        val handle = "@" + cleanName.lowercase().replace(Regex("[^a-z0-9]"), "_").take(18)
        context.cinemoraDataStore.edit { prefs ->
            prefs[Keys.DISPLAY_NAME] = cleanName
            prefs[Keys.HANDLE] = handle
            prefs[Keys.PREFERRED_AUDIO] = preferredAudio
            prefs[Keys.PREFERRED_SUBTITLE] = preferredSubtitle
            prefs[Keys.DATA_SAVER] = dataSaverEnabled
            prefs[Keys.AUTO_PLAY_NEXT] = autoPlayNext
        }
    }

    suspend fun addRecentSearch(query: String) {
        val trimmed = query.trim()
        if (trimmed.length < 2) return
        context.cinemoraDataStore.edit { prefs ->
            val current = prefs[Keys.RECENT_SEARCHES].orEmpty()
                .split("||")
                .filter { it.isNotBlank() && !it.equals(trimmed, ignoreCase = true) }
            val updated = (listOf(trimmed) + current).take(6)
            prefs[Keys.RECENT_SEARCHES] = updated.joinToString("||")
        }
    }
}
