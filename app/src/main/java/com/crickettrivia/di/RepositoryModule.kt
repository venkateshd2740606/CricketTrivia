package com.crickettrivia.di

import com.crickettrivia.data.repository.ChallengeRepositoryImpl
import com.crickettrivia.data.repository.GameRepositoryImpl
import com.crickettrivia.data.repository.PreferencesRepositoryImpl
import com.crickettrivia.data.repository.ProgressionRepositoryImpl
import com.crickettrivia.domain.repository.ChallengeRepository
import com.crickettrivia.domain.repository.GameRepository
import com.crickettrivia.domain.repository.PreferencesRepository
import com.crickettrivia.domain.repository.ProgressionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton abstract fun bindGameRepository(impl: GameRepositoryImpl): GameRepository
    @Binds @Singleton abstract fun bindChallengeRepository(impl: ChallengeRepositoryImpl): ChallengeRepository
    @Binds @Singleton abstract fun bindProgressionRepository(impl: ProgressionRepositoryImpl): ProgressionRepository
    @Binds @Singleton abstract fun bindPreferencesRepository(impl: PreferencesRepositoryImpl): PreferencesRepository
}
