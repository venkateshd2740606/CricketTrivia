package com.crickettrivia.engine

import com.crickettrivia.domain.model.CricketCategory
import com.crickettrivia.domain.model.CricketTriviaQuestion

object QuestionBank {

    val all: List<CricketTriviaQuestion> = listOf(
        // IPL (6)
        q(1, CricketCategory.IPL, "Which team won the inaugural IPL season in 2008?", listOf("Rajasthan Royals", "Chennai Super Kings", "Mumbai Indians", "Deccan Chargers"), 0),
        q(2, CricketCategory.IPL, "Who holds the record for most IPL runs?", listOf("Virat Kohli", "Rohit Sharma", "David Warner", "Shikhar Dhawan"), 0),
        q(3, CricketCategory.IPL, "Which franchise has won the most IPL titles?", listOf("Chennai Super Kings", "Mumbai Indians", "Kolkata Knight Riders", "Sunrisers Hyderabad"), 1),
        q(4, CricketCategory.IPL, "What does IPL stand for?", listOf("Indian Premier League", "International Premier League", "Indian Professional League", "Interstate Premier League"), 0),
        q(5, CricketCategory.IPL, "Which city hosts the Royal Challengers Bengaluru?", listOf("Mumbai", "Chennai", "Bengaluru", "Hyderabad"), 2),
        q(6, CricketCategory.IPL, "How many teams compete in the IPL (2024 onward)?", listOf("8", "10", "12", "6"), 1),

        // World Cup (6)
        q(7, CricketCategory.WORLD_CUP, "Which country won the 2011 Cricket World Cup?", listOf("Australia", "India", "Sri Lanka", "England"), 1),
        q(8, CricketCategory.WORLD_CUP, "Who captained India to the 1983 World Cup victory?", listOf("Sunil Gavaskar", "Kapil Dev", "Mohinder Amarnath", "Ravi Shastri"), 1),
        q(9, CricketCategory.WORLD_CUP, "Which nation has won the most ODI World Cups?", listOf("India", "West Indies", "Australia", "England"), 2),
        q(10, CricketCategory.WORLD_CUP, "In which year was the first Cricket World Cup held?", listOf("1971", "1975", "1979", "1983"), 1),
        q(11, CricketCategory.WORLD_CUP, "Which country hosted the 2019 Cricket World Cup?", listOf("Australia", "India", "England & Wales", "South Africa"), 2),
        q(12, CricketCategory.WORLD_CUP, "Who won the 2023 Cricket World Cup?", listOf("India", "Australia", "England", "New Zealand"), 1),

        // Players (6)
        q(13, CricketCategory.PLAYERS, "Who is known as the 'God of Cricket' in India?", listOf("Virat Kohli", "Sachin Tendulkar", "MS Dhoni", "Rahul Dravid"), 1),
        q(14, CricketCategory.PLAYERS, "Which bowler has the most Test wickets?", listOf("Muttiah Muralitharan", "Shane Warne", "Anil Kumble", "James Anderson"), 0),
        q(15, CricketCategory.PLAYERS, "Who scored 100 international centuries?", listOf("Ricky Ponting", "Sachin Tendulkar", "Virat Kohli", "Brian Lara"), 1),
        q(16, CricketCategory.PLAYERS, "Which player is nicknamed 'Hitman'?", listOf("Rohit Sharma", "Hardik Pandya", "KL Rahul", "Shubman Gill"), 0),
        q(17, CricketCategory.PLAYERS, "Who holds the record for highest individual ODI score (264)?", listOf("Rohit Sharma", "Martin Guptill", "Virender Sehwag", "Chris Gayle"), 0),
        q(18, CricketCategory.PLAYERS, "Which wicketkeeper led India to the 2007 T20 World Cup win?", listOf("MS Dhoni", "Dinesh Karthik", "Rishabh Pant", "Wriddhiman Saha"), 0),

        // Rules (6)
        q(19, CricketCategory.RULES, "How many balls are in one over?", listOf("4", "5", "6", "8"), 2),
        q(20, CricketCategory.RULES, "What is LBW short for?", listOf("Leg Before Wicket", "Long Ball Wide", "Leg By Wicket", "Line Before Wicket"), 0),
        q(21, CricketCategory.RULES, "How many players are on a cricket team on the field?", listOf("9", "10", "11", "12"), 2),
        q(22, CricketCategory.RULES, "What is the maximum number of overs in a T20 match per side?", listOf("15", "20", "25", "50"), 1),
        q(23, CricketCategory.RULES, "How many runs is a boundary worth if the ball crosses the rope on the ground?", listOf("2", "4", "6", "1"), 1),
        q(24, CricketCategory.RULES, "What does DRS stand for in cricket?", listOf("Decision Review System", "Direct Replay System", "Digital Review Score", "Delayed Run System"), 0),

        // General (6)
        q(25, CricketCategory.GENERAL, "What shape is a cricket ball?", listOf("Round", "Oval", "Square", "Hexagonal"), 0),
        q(26, CricketCategory.GENERAL, "Which format is the shortest?", listOf("Test", "ODI", "T20", "First-class"), 2),
        q(27, CricketCategory.GENERAL, "What is the name of the three wooden sticks behind the batter?", listOf("Posts", "Stumps", "Pillars", "Bails"), 1),
        q(28, CricketCategory.GENERAL, "Which country invented cricket?", listOf("Australia", "India", "England", "South Africa"), 2),
        q(29, CricketCategory.GENERAL, "What color ball is used in day-night ODIs?", listOf("White", "Red", "Pink", "Yellow"), 2),
        q(30, CricketCategory.GENERAL, "How long is a Test match scheduled to last?", listOf("3 days", "4 days", "5 days", "7 days"), 2)
    )

    fun byCategory(category: CricketCategory): List<CricketTriviaQuestion> =
        all.filter { it.category == category }

    fun byId(id: Int): CricketTriviaQuestion? = all.find { it.id == id }

    private fun q(
        id: Int,
        category: CricketCategory,
        question: String,
        options: List<String>,
        correctIndex: Int
    ) = CricketTriviaQuestion(id, category, question, options, correctIndex)
}
