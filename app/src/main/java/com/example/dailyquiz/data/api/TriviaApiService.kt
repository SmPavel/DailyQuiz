package com.example.dailyquiz.data.api

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query
import com.example.dailyquiz.data.model.TriviaResponse

interface TriviaApiService {
    @GET("api.php")
    suspend fun getQuestions(
        @Query("amount") amount: Int,
        @Query("type") type: String,
        @Query("category") category: Int,
        @Query("difficulty") difficulty: String
    ): Response<TriviaResponse>
}
