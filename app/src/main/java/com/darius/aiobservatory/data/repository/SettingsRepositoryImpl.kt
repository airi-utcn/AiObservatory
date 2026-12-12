package com.darius.aiobservatory.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import com.darius.aiobservatory.R
import com.darius.aiobservatory.data.local.preferences.PreferenceKeys
import com.darius.aiobservatory.domain.model.ThemeMode
import com.darius.aiobservatory.domain.repository.SettingsRepository
import com.darius.aiobservatory.domain.util.Resource
import com.darius.aiobservatory.domain.util.UiText
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import timber.log.Timber
import java.io.IOException
import javax.inject.Inject

class SettingsRepositoryImpl @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : SettingsRepository {

    override fun observeThemeMode(): Flow<ThemeMode> = dataStore.data
        .catch { e ->
            if (e is IOException) {
                Timber.e(e, "Failed to read preferences")
                emit(emptyPreferences())
            } else {
                throw e
            }
        }
        .map { prefs ->
            prefs[PreferenceKeys.THEME_MODE]
                ?.let { stored -> ThemeMode.entries.firstOrNull { it.name == stored } }
                ?: ThemeMode.SYSTEM
        }
        .distinctUntilChanged()

    override suspend fun setThemeMode(mode: ThemeMode): Resource<Unit> = try {
        dataStore.edit { prefs -> prefs[PreferenceKeys.THEME_MODE] = mode.name }
        Resource.Success(Unit)
    } catch (e: IOException) {
        Timber.e(e, "Failed to persist theme mode")
        Resource.Error(UiText.StringResource(R.string.error_saving_settings), e)
    }
}
