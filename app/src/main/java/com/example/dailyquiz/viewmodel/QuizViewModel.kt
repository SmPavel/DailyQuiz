package com.example.dailyquiz.viewmodel

import android.os.CountDownTimer
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailyquiz.data.model.Question
import com.example.dailyquiz.data.repository.QuestionRepository
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

class QuizViewModel(private val repository: QuestionRepository) : ViewModel() {
    private val _questions = MutableLiveData<List<Question>>()
    val questions: LiveData<List<Question>> = _questions

    private val _currentQuestionIndex = MutableLiveData(0)
    val currentQuestionIndex: LiveData<Int> = _currentQuestionIndex

    private val _score = MutableLiveData(0)
    val score: LiveData<Int> = _score

    private val _timerProgress = MutableLiveData(100)
    val timerProgress: LiveData<Int> = _timerProgress

    private val _errorMessage = MutableLiveData<String>() // Добавлено исправление
    val errorMessage: LiveData<String> = _errorMessage

    private val _isQuizFinished = MutableLiveData(false)
    val isQuizFinished: LiveData<Boolean> = _isQuizFinished

    private var timer: CountDownTimer? = null

    fun fetchQuestions(amount: Int = 5, type: String = "multiple", category: Int = 9, difficulty: String = "easy") {
        viewModelScope.launch {
            try {
                _questions.value = repository.getQuestions(amount, type, category, difficulty)
                startTimer()
            } catch (e: Exception) {
                _errorMessage.value = "Ошибка: ${e.message}"
            }
        }
    }

    private fun startTimer() {
        timer?.cancel()
        timer = object : CountDownTimer(30000, 100) {
            override fun onTick(millisUntilFinished: Long) {
                _timerProgress.value = (millisUntilFinished / 300).toInt()
            }
            override fun onFinish() {
                nextQuestion()
            }
        }.start()
    }

    fun checkAnswer(selectedOption: String) {
        timer?.cancel()
        val currentQuestion = _questions.value?.get(_currentQuestionIndex.value ?: 0)
        if (currentQuestion?.correctAnswer == selectedOption) {
            _score.value = (_score.value ?: 0) + 1
        }
        nextQuestion()
    }

    private fun nextQuestion() {
        if (_currentQuestionIndex.value!! < (_questions.value?.size?.minus(1) ?: 0)) {
            _currentQuestionIndex.value = _currentQuestionIndex.value!! + 1
            startTimer()
        } else {
            _isQuizFinished.value = true
        }
    }

    override fun onCleared() {
        timer?.cancel()
        super.onCleared()
    }
}
