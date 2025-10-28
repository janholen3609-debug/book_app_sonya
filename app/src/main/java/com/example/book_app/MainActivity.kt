package com.example.book_app

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import com.example.book_app.ui.theme.Book_appTheme

private const val TAG = "MainActivity"
private const val KEY_INDEX = "index"

class MainActivity :AppCompatActivity() {
    private lateinit var trueButton : Button
    private lateinit var falseButton: Button
    private lateinit var nextButton: Button
    private lateinit var prevButton: Button
    private lateinit var textView: TextView
    private var right_answers = 0
    private var count = 0

    private val bookAppViewModel: BookAppViewModel by
    lazy {
        ViewModelProvider(this)[BookAppViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "OnCreate(Bundle) called")
        setContentView(R.layout.activity_main)

        trueButton = findViewById(R.id.true_button)
        falseButton = findViewById(R.id.false_button)
        nextButton = findViewById(R.id.next_button)
        textView = findViewById(R.id.question_text)
        prevButton = findViewById(R.id.buttonPrev)

        trueButton.setOnClickListener { view : View ->
                checkAnswer(true)
            trueButton.isEnabled = false
            falseButton.isEnabled = false

        }

        falseButton.setOnClickListener { view: View->
            checkAnswer(false)
            trueButton.isEnabled = false
            falseButton.isEnabled = false
        }

        updateQuestion()
        nextButton.setOnClickListener { view: View ->

            bookAppViewModel.moveToNext()
            trueButton.isEnabled = true
            falseButton.isEnabled = true
            /*if (count == questions.size)
                Toast.makeText(
                    this,
                    "Количество правильных ответов равно " + right_answers*100/questions.size + "%",
                    Toast.LENGTH_SHORT
                ).show()*/
            updateQuestion()
        }

        prevButton.setOnClickListener { view: View ->
            /*if (currentIndex == 0)
                currentIndex = questions.size - 1
            else
                currentIndex = (currentIndex - 1) %  questions.size*/
            updateQuestion()
        }
    }
    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart() called")
    }
    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume() called")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause() called")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop() called")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy() called")
    }


    private fun updateQuestion()
    {
        val questionTextResId = bookAppViewModel.currentQuestionText
        textView.setText(questionTextResId)
    }
    private fun checkAnswer(answer: Boolean)
    {
        val correctAnswer = bookAppViewModel.currentQuestionAnswer
        if (correctAnswer == answer) {
            Toast.makeText(
                this,
                R.string.correct_answer,
                Toast.LENGTH_SHORT
            ).show()
            right_answers += 1
            count += 1
        }
        else {
            Toast.makeText(
                this,
                R.string.incorrect_answer,
                Toast.LENGTH_SHORT
            ).show()
            count += 1
        }
    }
}