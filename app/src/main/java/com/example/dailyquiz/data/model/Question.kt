package com.example.dailyquiz.data.model

data class Question(
    val category: String,
    val type: String,
    val difficulty: String,
    val question: String,
    val correctAnswer: String,
    val incorrectAnswers: List<String>
)

data class TriviaResponse(
    val responseCode: Int,
    val results: List<Question>
)
