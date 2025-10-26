package com.example.book_app

import android.util.Log
import androidx.lifecycle.ViewModel

private const val TAG = "BookAppViewModel"

class BookAppViewModel : ViewModel() {

    private val questions = listOf(
        Question(R.string.questtion_text1, true),
        Question(R.string.questtion_text2, false),
        Question(R.string.questtion_text3, true),
        Question(R.string.questtion_text4, false),
        Question(R.string.questtion_text5, true),
        Question(R.string.questtion_text6, false),
        Question(R.string.questtion_text7, true),
    )
    var currentIndex = 0

    val currentQuestionAnswer: Boolean
        get() = questions[currentIndex].answer
    val currentQuestionText: Int
        get() = questions[currentIndex].textResId
    fun moveToNext() {
        currentIndex = (currentIndex + 1) %  questions.size
    }
}
