package com.example.dailyquiz.data.repository

import com.example.dailyquiz.data.api.RetrofitClient
import com.example.dailyquiz.data.model.Question

class QuestionRepository {
    suspend fun getQuestions(
        amount: Int,
        type: String,
        category: Int,
        difficulty: String
    ): List<Question> {
        val response = RetrofitClient.apiService.getQuestions(amount, type, category, difficulty)
        if (response.isSuccessful) {
            return response.body()?.results ?: throw Exception("No questions found")
        } else {
            throw Exception("API error: ${response.code()}")
        }
    }
}

