package com.example.letsquiz.utils

import com.example.letsquiz.R
import com.example.letsquiz.model.Question

object Constants {

    const val USER_NAME="user_name"
    const val TOTAL_QUESTIONS="total_questions"
    const val SCORE="corrected_answers"
    fun getQuestions(): MutableList<Question> {
        val questions = mutableListOf<Question>()

        val quest1 = Question(
            1, "What country does this flag belong to?", R.drawable.italyflag,
            "India", "Iran", "Italy", "Ireland", 3
        )
        questions.add(quest1)

        val quest2 = Question(
            2, "What country does this flag belong to?", R.drawable.argentinaflag,
            "Mexico", "Iceland", "France", "Argentina", 4
        )
        questions.add(quest2)

        val quest3 = Question(
            3, "What country does this flag belong to?", R.drawable.brazilflag,
            "Brazil", "South Korea", "Germany", "Italy", 1
        )
        questions.add(quest3)

        val quest4 = Question(
            4, "What country does this flag belong to?", R.drawable.finlandmap,
            "Nigeria", "France", "Finland", "Mexico", 3
        )
        questions.add(quest4)

        val quest5 = Question(
            5, "What country does this flag belong to?", R.drawable.indiaflag,
            "India", "Pakistan", "Bangladesh", "Nepal", 1
        )
        questions.add(quest5)

        val quest6 = Question(
            6, "What country does this flag belong to?", R.drawable.franceflag,
            "Germany", "France", "Belgium", "Spain", 2
        )
        questions.add(quest6)

        val quest7 = Question(
            7, "What country does this flag belong to?", R.drawable.germanyflag,
            "Russia", "Poland", "Germany", "USA", 3
        )
        questions.add(quest7)

        val quest8 = Question(
            8, "What country does this flag belong to?", R.drawable.greeceflag,
            "Greece", "Turkey", "Egypt", "Italy", 1
        )
        questions.add(quest8)

        val quest9 = Question(
            9, "What country does this flag belong to?", R.drawable.israelflag,
            "Jordan", "Lebanon", "Palestine", "Israel", 4
        )
        questions.add(quest9)

        val quest10 = Question(
            10, "What country does this flag belong to?", R.drawable.ukraineflag,
            "Italy","Netherland","Ukrane","Canada",3,
        )
        questions.add(quest10)
        return questions
    }
}