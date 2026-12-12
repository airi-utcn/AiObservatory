package com.darius.aiobservatory.domain.repository

import com.darius.aiobservatory.domain.model.ThemeMode
import com.darius.aiobservatory.domain.util.Resource
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    fun observeThemeMode(): Flow<ThemeMode>
    suspend fun setThemeMode(mode: ThemeMode): Resource<Unit>
}
