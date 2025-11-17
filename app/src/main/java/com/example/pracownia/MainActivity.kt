package com.example.pracownia

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts.StartActivityForResult
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var text : TextView
    private lateinit var falseButton :Button
    private lateinit var trueButton :Button
    private lateinit var nextButton :Button
    private lateinit var showHintButton: Button

    private var currentQuestion = 0
    private var answerWasShown = false

    private val questions : Array<Question> = arrayOf(
        Question(R.string.q1, true),
        Question(R.string.q2, false),
        Question(R.string.q3, true),
        Question(R.string.q4, false),
        Question(R.string.q5, true)
    )

    companion object {
        private const val KEY_CURRENT_QUESTION: String = "currentQuestion"
        const val KEY_EXTRA_ANSWER = "correctAnswer"
        const val KEY_EXTRA_ANSWER_SHOWN = "answerShown"
    }

    private val startForResult = registerForActivityResult(
        StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            answerWasShown = result.data?.getBooleanExtra(
                PromptActivity.KEY_EXTRA_ANSWER_SHOWN,
                false
            ) ?: false
            Log.d("MainActivity", "answer was shown: $answerWasShown")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (savedInstanceState != null) {
            currentQuestion = savedInstanceState.getInt(KEY_CURRENT_QUESTION, 0)
        }

        setContentView(R.layout.activity_main)

        text = findViewById(R.id.text)
        falseButton = findViewById(R.id.buttonFalse)
        trueButton = findViewById(R.id.buttonTrue)
        nextButton = findViewById(R.id.buttonNext)
        showHintButton = findViewById(R.id.buttonHint)

        nextButton.setOnClickListener{
            currentQuestion = (currentQuestion + 1) % questions.size
            answerWasShown = false
            setNextQuestion()
        }

        trueButton.setOnClickListener{
            checkAnswerCorrectness(true)
        }

        falseButton.setOnClickListener{
            checkAnswerCorrectness(false)
        }

        showHintButton.setOnClickListener {
            val intent = Intent(this, PromptActivity::class.java)
            val correctAnswer = questions[currentQuestion].trueAnswer
            intent.putExtra(KEY_EXTRA_ANSWER, correctAnswer)
            startForResult.launch(intent)
        }

        setNextQuestion()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        Log.d(
            "MainActivity",
            "Wywołanie metody onSaveInstanceState, current question $currentQuestion"
        )
        outState.putInt(KEY_CURRENT_QUESTION, currentQuestion)
    }

    private fun checkAnswerCorrectness (userAnswer: Boolean) {
        var messageId: Int

        if (answerWasShown) {
            messageId = R.string.answer_was_shown
        } else {
            if (userAnswer == questions[currentQuestion].trueAnswer) {
                messageId = R.string.trueAnswer
            } else {
                messageId = R.string.falseAnswer
            }
        }

        Toast.makeText(this, messageId, Toast.LENGTH_SHORT).show()
    }

    private fun setNextQuestion(){
        text.setText(questions[currentQuestion].questionId)
    }
}
