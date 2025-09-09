package com.example.quizapp.data

import com.example.quizapp.Model.Question


val sampleQuestions = listOf(
    Question(
        id = 1,
        text = "What is the capital of France?",
        options = listOf("Berlin", "Paris", "Madrid", "Rome"),
        correctAnswerIndex = 1,
        topic = "Geography"
    ),
    Question(
        id = 2,
        text = "Which planet is known as the Red Planet?",
        options = listOf("Earth", "Mars", "Jupiter", "Venus"),
        correctAnswerIndex = 1,
        topic = "Science"
    ),
    Question(
        id = 3,
        text = "Who wrote 'Romeo and Juliet'?",
        options = listOf("Shakespeare", "Dickens", "Tolkien", "Austen"),
        correctAnswerIndex = 0,
        topic = "Literature"
    ),
)