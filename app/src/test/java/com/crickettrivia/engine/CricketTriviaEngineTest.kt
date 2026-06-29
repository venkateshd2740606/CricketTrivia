package com.crickettrivia.engine

import com.crickettrivia.domain.model.Difficulty
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CricketTriviaEngineTest {

    @Test
    fun tutorialLevel_isValid() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        assertTrue(CricketTriviaEngine.validateLevel(level))
    }

    @Test
    fun submitAnswer_correctAnswer_increasesScoreAndStreak() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        val game = CricketTriviaEngine.createInitialGame(level)
        val question = game.currentQuestion!!
        val updated = CricketTriviaEngine.submitAnswer(game, question.correctIndex)
        assertEquals(1, updated.score)
        assertEquals(1, updated.streak)
        assertEquals(1, updated.moves)
    }

    @Test
    fun submitAnswer_wrongAnswer_resetsStreak() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = CricketTriviaEngine.createInitialGame(level)
        val question = game.currentQuestion!!
        val wrongIndex = (0 until 4).first { it != question.correctIndex }
        game = CricketTriviaEngine.submitAnswer(game, question.correctIndex)
        game = game.copy(
            level = CricketTriviaGenerator.generate(99L, 1, Difficulty.EASY),
            currentQuestionIndex = 0,
            answers = List(5) { null },
            score = 1,
            streak = 1
        )
        val wrongGame = CricketTriviaEngine.createInitialGame(level)
        val wrongQuestion = wrongGame.currentQuestion!!
        val wrongOption = (0 until 4).first { it != wrongQuestion.correctIndex }
        val updated = CricketTriviaEngine.submitAnswer(wrongGame, wrongOption)
        assertEquals(0, updated.score)
        assertEquals(0, updated.streak)
    }

    @Test
    fun completeQuiz_marksGameCompleted() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = CricketTriviaEngine.createInitialGame(level)
        repeat(level.questions.size) {
            val question = game.currentQuestion!!
            game = CricketTriviaEngine.submitAnswer(game, question.correctIndex)
            game = CricketTriviaEngine.advanceQuestion(game)
        }
        assertTrue(game.isCompleted)
        assertEquals(level.questions.size, game.score)
    }

    @Test
    fun generatedLevel_isValid() {
        val level = CricketTriviaGenerator.generate(12345L, 1, Difficulty.EASY)
        assertTrue(CricketTriviaEngine.validateLevel(level))
        assertEquals(5, level.questions.size)
    }

    @Test
    fun generator_sameSeed_producesSameQuestions() {
        val a = CricketTriviaGenerator.generate(999L, 5, Difficulty.MEDIUM)
        val b = CricketTriviaGenerator.generate(999L, 5, Difficulty.MEDIUM)
        assertEquals(a.questions.map { it.id }, b.questions.map { it.id })
    }

    @Test
    fun applyHint_eliminatesWrongOption() {
        val level = CricketTriviaGenerator.generate(42L, 1, Difficulty.EASY)
        val game = CricketTriviaEngine.createInitialGame(level)
        assertTrue(CricketTriviaEngine.canApplyHint(game))
        val updated = CricketTriviaEngine.applyHint(game)
        assertEquals(1, updated.hintsUsed)
        val eliminated = updated.eliminatedOptions[updated.currentQuestionIndex]
        assertEquals(1, eliminated.size)
        val question = updated.currentQuestion!!
        assertFalse(eliminated.contains(question.correctIndex))
    }

    @Test
    fun p2pMoveFormat_roundTrips() {
        val payload = CricketTriviaEngine.formatP2PMove(2, 3)
        assertEquals("answer:2:3", payload)
        val parsed = CricketTriviaEngine.parseP2PMove(payload)
        assertNotNull(parsed)
        assertEquals(2, parsed!!.first)
        assertEquals(3, parsed.second)
    }

    @Test
    fun questionBank_coversAllCategories() {
        val categories = QuestionBank.all.map { it.category }.toSet()
        assertEquals(5, categories.size)
    }

    @Test
    fun questionBank_hasAtLeast20Questions() {
        assertTrue(QuestionBank.all.size >= 20)
    }
}
