package com.crickettrivia.di

import android.content.Context
import androidx.room.Room
import com.crickettrivia.data.local.database.CricketTriviaDatabase
import com.crickettrivia.data.local.database.dao.AchievementDao
import com.crickettrivia.data.local.database.dao.ChallengeDao
import com.crickettrivia.data.local.database.dao.EconomyDao
import com.crickettrivia.data.local.database.dao.GameDao
import com.crickettrivia.data.local.database.dao.ProfileDao
import com.crickettrivia.data.local.database.dao.StatsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): CricketTriviaDatabase =
        Room.databaseBuilder(context, CricketTriviaDatabase::class.java, "crickettrivia.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideGameDao(db: CricketTriviaDatabase): GameDao = db.gameDao()
    @Provides fun provideStatsDao(db: CricketTriviaDatabase): StatsDao = db.statsDao()
    @Provides fun provideAchievementDao(db: CricketTriviaDatabase): AchievementDao = db.achievementDao()
    @Provides fun provideChallengeDao(db: CricketTriviaDatabase): ChallengeDao = db.challengeDao()
    @Provides fun provideEconomyDao(db: CricketTriviaDatabase): EconomyDao = db.economyDao()
    @Provides fun provideProfileDao(db: CricketTriviaDatabase): ProfileDao = db.profileDao()
}
