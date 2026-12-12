package com.darius.aiobservatory.domain.usecase

import com.darius.aiobservatory.domain.model.ThemeMode
import com.darius.aiobservatory.domain.repository.SettingsRepository
import com.darius.aiobservatory.domain.util.Resource
import javax.inject.Inject

class SetThemeModeUseCase @Inject constructor(
    private val repository: SettingsRepository
) {
    suspend operator fun invoke(mode: ThemeMode): Resource<Unit> = repository.setThemeMode(mode)
}
