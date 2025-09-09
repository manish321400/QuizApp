package com.example.quizapp.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.quizapp.viewmodel.QuizViewModel

@Composable
fun QuizScreen(viewModel: QuizViewModel) {
    val currentQuestion = viewModel.currentQuestion

    if (currentQuestion == null) {
        // Fallback if no questions, but assuming we have some
        Text(text = "No questions available")
        return
    }

    // Check if quiz is completed
    val isQuizCompleted = viewModel.currentQuestionIndex >= viewModel.questions.size - 1 && viewModel.showFeedback

    if (isQuizCompleted) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Quiz Completed!",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Final Score: ${viewModel.score}/${viewModel.questions.size}",
                style = MaterialTheme.typography.titleLarge
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { viewModel.resetQuiz() }) {
                Text(text = "Restart Quiz")
            }
        }
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "Topic: ${currentQuestion.topic}", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = currentQuestion.text, style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(16.dp))

            // Timer
            Text(text = "Time left: ${viewModel.timeLeft}s", style = MaterialTheme.typography.bodyLarge)

            Spacer(modifier = Modifier.height(16.dp))

            // Options
            currentQuestion.options.forEachIndexed { index, option ->
                Button(
                    onClick = { if (!viewModel.showFeedback) viewModel.selectAnswer(index) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (viewModel.selectedAnswerIndex == index) {
                            if (viewModel.isCorrect) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                        } else MaterialTheme.colorScheme.secondary
                    )
                ) {
                    Text(text = option)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Feedback
            if (viewModel.showFeedback) {
                Text(
                    text = if (viewModel.isCorrect) "Correct!" else "Incorrect! Correct answer: ${currentQuestion.options[currentQuestion.correctAnswerIndex]}",
                    color = if (viewModel.isCorrect) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                )
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = { viewModel.nextQuestion() }) {
                    Text(text = if (viewModel.currentQuestionIndex < viewModel.questions.size - 1) "Next" else "Finish")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Current Score
            Text(text = "Score: ${viewModel.score}/${viewModel.questions.size}")
        }
    }
}