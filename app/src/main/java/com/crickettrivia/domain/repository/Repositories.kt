package com.crickettrivia.domain.repository

import com.crickettrivia.domain.model.Achievement
import com.crickettrivia.domain.model.ChallengeRecord
import com.crickettrivia.domain.model.ChallengeType
import com.crickettrivia.domain.model.CricketTriviaGame
import com.crickettrivia.domain.model.CricketTriviaLevel
import com.crickettrivia.domain.model.Difficulty
import com.crickettrivia.domain.model.EconomyState
import com.crickettrivia.domain.model.PuzzleProfile
import com.crickettrivia.domain.model.UserStats
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    suspend fun createNewGame(difficulty: Difficulty, levelNumber: Int): CricketTriviaGame
    suspend fun createGameFromSeed(seed: Long, levelNumber: Int, difficulty: Difficulty): CricketTriviaGame
    suspend fun createTutorialGame(tutorialIndex: Int): CricketTriviaGame?
    suspend fun createEndlessGame(wave: Int): CricketTriviaGame
    suspend fun saveGame(game: CricketTriviaGame): Long
    suspend fun getGame(gameId: Long): CricketTriviaGame?
    suspend fun getInProgressGame(): CricketTriviaGame?
    fun observeInProgressGame(): Flow<CricketTriviaGame?>
    suspend fun completeGame(game: CricketTriviaGame): CricketTriviaGame
    suspend fun abandonGame(gameId: Long)
    suspend fun getLevel(seed: Long, levelNumber: Int, difficulty: Difficulty): CricketTriviaLevel
}

interface ChallengeRepository {
    suspend fun getChallenge(type: ChallengeType, key: String): ChallengeRecord?
    suspend fun createChallenge(type: ChallengeType, key: String, difficulty: Difficulty): ChallengeRecord
    suspend fun resolveActiveChallenge(type: ChallengeType): ChallengeRecord
    fun observeActiveChallenge(type: ChallengeType): Flow<ChallengeRecord?>
    suspend fun completeChallenge(record: ChallengeRecord, timeSeconds: Long, moves: Int): ChallengeRecord
    fun observeChallengeHistory(type: ChallengeType): Flow<List<ChallengeRecord>>
    suspend fun getCurrentStreak(type: ChallengeType): Int
    suspend fun getChallengeGame(record: ChallengeRecord): CricketTriviaGame
}

interface ProgressionRepository {
    fun observeStats(): Flow<UserStats>
    suspend fun getStats(): UserStats
    suspend fun updateStatsAfterGame(game: CricketTriviaGame)
    suspend fun grantChallengeRewards(rewardCoins: Int, rewardXp: Int)
    fun observePuzzleProfile(): Flow<PuzzleProfile>
    suspend fun getPuzzleProfile(): PuzzleProfile
    fun observeAchievements(): Flow<List<Achievement>>
    suspend fun checkAndUnlockAchievements(
        game: CricketTriviaGame,
        sameDevicePlayed: Boolean = false
    ): List<Achievement>
    fun observeEconomy(): Flow<EconomyState>
    suspend fun getEconomy(): EconomyState
    suspend fun spendCoins(amount: Int): Boolean
    suspend fun earnCoins(amount: Int)
    suspend fun unlockTheme(themeId: String): Boolean
}

interface PreferencesRepository {
    fun getUserPreferences(): Flow<com.crickettrivia.domain.model.UserPreferences>
    suspend fun updatePreferences(transform: (com.crickettrivia.domain.model.UserPreferences) -> com.crickettrivia.domain.model.UserPreferences)
    suspend fun getCampaignLevel(difficulty: Difficulty): Int
    suspend fun advanceCampaignLevel(difficulty: Difficulty): Int
}
