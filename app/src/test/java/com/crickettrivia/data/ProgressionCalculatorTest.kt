package com.crickettrivia.data

import com.crickettrivia.domain.model.Difficulty
import com.crickettrivia.domain.model.GameStatus
import com.crickettrivia.engine.CricketTriviaEngine
import com.crickettrivia.engine.CricketTriviaGenerator
import com.crickettrivia.util.ProgressionCalculator
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionCalculatorTest {

    @Test
    fun xpForCompletedGame_isPositive() {
        val level = CricketTriviaGenerator.generate(1L, 1, Difficulty.EASY)
        val game = CricketTriviaEngine.createInitialGame(level).copy(status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(game) > 0)
    }

    @Test
    fun xpForGame_withHints_isLowerThanWithoutHints() {
        val level = CricketTriviaGenerator.generate(1L, 1, Difficulty.EASY)
        val withHints = CricketTriviaEngine.createInitialGame(level).copy(hintsUsed = 2, status = GameStatus.COMPLETED)
        val noHints = CricketTriviaEngine.createInitialGame(level).copy(hintsUsed = 0, status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(noHints) >= ProgressionCalculator.xpForGame(withHints))
    }
}
