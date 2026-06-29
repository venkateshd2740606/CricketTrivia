package com.crickettrivia.engine

import com.crickettrivia.domain.model.CricketCategory
import com.crickettrivia.domain.model.CricketTriviaLevel
import com.crickettrivia.domain.model.CricketTriviaQuestion
import com.crickettrivia.domain.model.Difficulty

object TutorialLevels {

    val all: List<CricketTriviaLevel> = listOf(
        level1Basics(),
        level2Categories(),
        level3WorldCup(),
        level4Mixed(),
        level5Challenge()
    )

    fun getTutorialLevel(index: Int): CricketTriviaLevel? = all.getOrNull(index)

    private fun level1Basics(): CricketTriviaLevel = CricketTriviaLevel(
        seed = 1,
        levelNumber = 1,
        difficulty = Difficulty.BEGINNER,
        isTutorial = true,
        questions = listOf(
            pick(19, CricketCategory.RULES),
            pick(1, CricketCategory.IPL),
            pick(13, CricketCategory.PLAYERS)
        )
    )

    private fun level2Categories(): CricketTriviaLevel = CricketTriviaLevel(
        seed = 2,
        levelNumber = 2,
        difficulty = Difficulty.BEGINNER,
        isTutorial = true,
        questions = listOf(
            pick(7, CricketCategory.WORLD_CUP),
            pick(3, CricketCategory.IPL),
            pick(20, CricketCategory.RULES),
            pick(25, CricketCategory.GENERAL)
        )
    )

    private fun level3WorldCup(): CricketTriviaLevel = CricketTriviaLevel(
        seed = 3,
        levelNumber = 3,
        difficulty = Difficulty.EASY,
        isTutorial = true,
        questions = listOf(
            pick(8, CricketCategory.WORLD_CUP),
            pick(9, CricketCategory.WORLD_CUP),
            pick(14, CricketCategory.PLAYERS),
            pick(21, CricketCategory.RULES),
            pick(26, CricketCategory.GENERAL)
        )
    )

    private fun level4Mixed(): CricketTriviaLevel = CricketTriviaLevel(
        seed = 4,
        levelNumber = 4,
        difficulty = Difficulty.EASY,
        isTutorial = true,
        questions = listOf(
            pick(11, CricketCategory.WORLD_CUP),
            pick(5, CricketCategory.IPL),
            pick(16, CricketCategory.PLAYERS),
            pick(23, CricketCategory.RULES),
            pick(28, CricketCategory.GENERAL)
        )
    )

    private fun level5Challenge(): CricketTriviaLevel = CricketTriviaLevel(
        seed = 5,
        levelNumber = 5,
        difficulty = Difficulty.MEDIUM,
        isTutorial = true,
        questions = listOf(
            pick(12, CricketCategory.WORLD_CUP),
            pick(2, CricketCategory.IPL),
            pick(17, CricketCategory.PLAYERS),
            pick(24, CricketCategory.RULES),
            pick(29, CricketCategory.GENERAL)
        )
    )

    private fun pick(id: Int, @Suppress("UNUSED_PARAMETER") category: CricketCategory): CricketTriviaQuestion =
        QuestionBank.byId(id)!!
}
