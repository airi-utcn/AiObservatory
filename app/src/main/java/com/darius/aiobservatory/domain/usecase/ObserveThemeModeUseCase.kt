package com.darius.aiobservatory.domain.usecase

import com.darius.aiobservatory.domain.model.ThemeMode
import com.darius.aiobservatory.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveThemeModeUseCase @Inject constructor(
    private val repository: SettingsRepository
) {
    operator fun invoke(): Flow<ThemeMode> = repository.observeThemeMode()
}
