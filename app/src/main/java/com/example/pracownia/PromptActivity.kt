package com.example.pracownia

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class PromptActivity : AppCompatActivity() {

    private lateinit var showHintButton: Button
    private lateinit var answerTextView: TextView

    private var correctAnswer: Boolean = false

    companion object {
        const val KEY_EXTRA_ANSWER_SHOWN = "answerShown"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_prompt)

        correctAnswer = intent.getBooleanExtra(
            MainActivity.KEY_EXTRA_ANSWER,
            false
        )

        showHintButton = findViewById(R.id.show_btn)
        answerTextView = findViewById(R.id.answerTextView)

        setAnswerShownResult(false)

        showHintButton.setOnClickListener {
            val answerTextId = if (correctAnswer) R.string.trueAnswer else R.string.falseAnswer
            answerTextView.setText(answerTextId)
            setAnswerShownResult(true)
        }
    }

    private fun setAnswerShownResult(answerShownResult: Boolean) {
        val resultIntent = Intent()
        resultIntent.putExtra(KEY_EXTRA_ANSWER_SHOWN, answerShownResult)
        setResult(RESULT_OK, resultIntent)
    }
}
