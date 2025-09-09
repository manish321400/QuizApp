package com.example.quizapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quizapp.data.sampleQuestions
import com.example.quizapp.Model.Question
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class QuizViewModel : ViewModel() {
    var questions by mutableStateOf(sampleQuestions)
    var currentQuestionIndex by mutableStateOf(0)
    var score by mutableStateOf(0)
    var selectedAnswerIndex by mutableStateOf<Int?>(null)
    var showFeedback by mutableStateOf(false)
    var isCorrect by mutableStateOf(false)
    var timeLeft by mutableStateOf(30)  // 30 seconds per question
    private var timerJob: Job? = null

    val currentQuestion: Question?
        get() = questions.getOrNull(currentQuestionIndex)

    init {
        startTimer()
    }

    fun selectAnswer(index: Int) {
        selectedAnswerIndex = index
        isCorrect = index == currentQuestion?.correctAnswerIndex
        showFeedback = true
        if (isCorrect) score++
        stopTimer()  // Stop timer on answer selection
    }

    fun nextQuestion() {
        if (currentQuestionIndex < questions.size - 1) {
            currentQuestionIndex++
            resetForNewQuestion()
        } else {
            // Quiz ended, handle end screen logic if needed
        }
    }

    fun resetQuiz() {
        currentQuestionIndex = 0
        score = 0
        resetForNewQuestion()
    }

    private fun resetForNewQuestion() {
        selectedAnswerIndex = null
        showFeedback = false
        timeLeft = 30
        startTimer()
    }

    private fun startTimer() {
        timerJob = viewModelScope.launch {
            while (timeLeft > 0) {
                delay(1000)
                timeLeft--
            }
            if (timeLeft == 0 && selectedAnswerIndex == null) {
                showFeedback = true  // Time up, show feedback without answer
                isCorrect = false
            }
        }
    }

    private fun stopTimer() {
        timerJob?.cancel()
    }
}