package com.crickettrivia.multiplayer

import com.crickettrivia.domain.model.CricketTriviaGame
import com.crickettrivia.domain.model.Difficulty
import com.crickettrivia.domain.model.MultiplayerMode
import com.crickettrivia.domain.model.MultiplayerSession
import com.crickettrivia.engine.CricketTriviaEngine
import com.crickettrivia.engine.CricketTriviaGenerator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PuzzleBotSession @Inject constructor() {
    private val _session = MutableStateFlow<MultiplayerSession?>(null)
    val session: StateFlow<MultiplayerSession?> = _session.asStateFlow()

    private var playerGame: CricketTriviaGame? = null
    private var botGame: CricketTriviaGame? = null
    private var playerName = "You"
    private val botName = "AI Bot"

    fun start(player: String, difficulty: Difficulty, seed: Long = System.currentTimeMillis()) {
        playerName = player
        val level = CricketTriviaGenerator.generate(seed, 1, difficulty)
        val game = CricketTriviaEngine.createInitialGame(level)
        playerGame = game
        botGame = game
        _session.value = MultiplayerSession(
            mode = MultiplayerMode.SAME_DEVICE,
            localPlayerName = playerName,
            remotePlayerName = botName,
            activePlayerName = playerName,
            isActive = true,
            seed = seed,
            difficulty = difficulty
        )
    }

    fun getPlayerGame(): CricketTriviaGame? = playerGame

    fun applyPlayerAnswer(optionIndex: Int): CricketTriviaGame? {
        val game = playerGame ?: return null
        var updated = CricketTriviaEngine.submitAnswer(game, optionIndex)
        updated = CricketTriviaEngine.advanceQuestion(updated)
        playerGame = updated
        botGame = updated
        return updated
    }

    fun applyBotMove(): CricketTriviaGame? {
        val game = botGame ?: return null
        val answer = CricketTriviaEngine.botAnswer(game) ?: return game
        var updated = CricketTriviaEngine.submitAnswer(game, answer)
        updated = CricketTriviaEngine.advanceQuestion(updated)
        playerGame = updated
        botGame = updated
        return updated
    }

    fun onPlayerWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            localScore = session.localScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    fun onBotWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            remoteScore = session.remoteScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    private fun startNewRound(session: MultiplayerSession) {
        val newSeed = session.seed + session.localScore + session.remoteScore
        val level = CricketTriviaGenerator.generate(newSeed, session.localScore + session.remoteScore + 1, session.difficulty)
        val game = CricketTriviaEngine.createInitialGame(level)
        playerGame = game
        botGame = game
    }

    fun isBotThinking(): Boolean = false

    fun end() {
        _session.value = null
        playerGame = null
        botGame = null
    }
}
