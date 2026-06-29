package com.crickettrivia.engine

import com.crickettrivia.domain.model.Difficulty
import com.crickettrivia.domain.model.GenerationProfile
import com.crickettrivia.domain.model.CricketCategory
import com.crickettrivia.domain.model.CricketTriviaLevel
import com.crickettrivia.domain.model.CricketTriviaQuestion
import kotlin.random.Random

object CricketTriviaGenerator {

    fun generate(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty,
        generationProfile: GenerationProfile = GenerationProfile()
    ): CricketTriviaLevel {
        val questionCount = questionCountFor(difficulty)
        val questions = selectQuestions(seed, questionCount, difficulty, generationProfile)
        return CricketTriviaLevel(
            seed = seed,
            levelNumber = levelNumber,
            difficulty = difficulty,
            questions = questions,
            isEndless = difficulty == Difficulty.ENDLESS
        )
    }

    fun generateForChallenge(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty
    ): CricketTriviaLevel = generate(seed, levelNumber, difficulty)

    fun seedFromLevelNumber(levelNumber: Int, difficulty: Difficulty): Long {
        val difficultyOffset = difficulty.ordinal * 100_000L
        return levelNumber.toLong() * 9973L + difficultyOffset + 42L
    }

    fun formatShareText(seed: Long, levelNumber: Int, difficulty: Difficulty): String =
        "Cricket Trivia\nSeed: $seed\nLevel: $levelNumber\nDifficulty: ${difficulty.name}"

    fun selectQuestions(
        seed: Long,
        count: Int,
        difficulty: Difficulty,
        profile: GenerationProfile = GenerationProfile()
    ): List<CricketTriviaQuestion> {
        val random = Random(seed)
        val pool = QuestionBank.all.shuffled(random)
        val categories = CricketCategory.entries.toList()
        val selected = mutableListOf<CricketTriviaQuestion>()
        val usedIds = mutableSetOf<Int>()

        val categoryOrder = categories.shuffled(random).toMutableList()
        repeat(count) { index ->
            val preferredCategory = categoryOrder[index % categoryOrder.size]
            val candidate = pool.firstOrNull { question ->
                question.id !in usedIds &&
                    (question.category == preferredCategory || index >= categories.size)
            } ?: pool.first { it.id !in usedIds }

            usedIds.add(candidate.id)
            selected.add(shuffleOptions(candidate, random.nextLong()))
        }

        return selected.map { shuffleOptions(it, random.nextLong()) }
    }

    fun shuffleOptions(question: CricketTriviaQuestion, shuffleSeed: Long): CricketTriviaQuestion {
        val random = Random(shuffleSeed)
        val indices = question.options.indices.shuffled(random)
        val shuffledOptions = indices.map { question.options[it] }
        val newCorrectIndex = indices.indexOf(question.correctIndex)
        return question.copy(options = shuffledOptions, correctIndex = newCorrectIndex)
    }

    private fun questionCountFor(difficulty: Difficulty): Int = when (difficulty) {
        Difficulty.BEGINNER, Difficulty.EASY, Difficulty.MEDIUM,
        Difficulty.HARD, Difficulty.EXPERT, Difficulty.MASTER -> CricketTriviaLevel.CAMPAIGN_QUESTIONS
        Difficulty.ENDLESS -> CricketTriviaLevel.CAMPAIGN_QUESTIONS
    }
}
