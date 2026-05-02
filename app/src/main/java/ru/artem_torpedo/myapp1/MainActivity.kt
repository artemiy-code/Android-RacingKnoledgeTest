package ru.artem_torpedo.myapp1

import android.graphics.Color
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.util.Log
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import ru.artem_torpedo.myapp1.databinding.ActivityLearnWordsBinding

class MainActivity : AppCompatActivity() {
    private var _binding: ActivityLearnWordsBinding? = null
    private val binding
        get() = _binding ?: throw Exception("Dan Ige you motherfuck")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityLearnWordsBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        lifecycleScope.launch {
            var i: Short = 0
            while (true) {
                delay(1L)
                binding.tvSeconds.text = (i++).toString()
                Log.i("!!!", "coroutines")
            }
        }
        
        val trainer = LearnWordsTrainer()
        createNextQuestion(trainer)

        with(binding) {
            btnContinue.setOnClickListener {
                markNeutralState(linearLayout1, tvVariantNumber1, tvAnswerOption1)
                markNeutralState(linearLayout2, tvVariantNumber2, tvAnswerOption2)
                markNeutralState(linearLayout3, tvVariantNumber3, tvAnswerOption3)
                markNeutralState(linearLayout4, tvVariantNumber4, tvAnswerOption4)
                createNextQuestion(trainer)
            }
            btnSkip.setOnClickListener {
                createNextQuestion(trainer)
            }
        }
    }

    private fun createNextQuestion(trainer: LearnWordsTrainer) {
        val question: Question? = trainer.getNextQuestion()
        with(binding) {
            if (question == null) {
                tvEnglishWord.isVisible = false
                linearLayoutMain.isVisible = false
                btnSkip.isVisible = false
            } else {
                tvEnglishWord.isVisible = true
                linearLayoutMain.isVisible = true
                btnSkip.isVisible = true
                tvEnglishWord.text = question.correctAnswer.original
                tvAnswerOption1.text = question.variants[0].translate
                tvAnswerOption2.text = question.variants[1].translate
                tvAnswerOption3.text = question.variants[2].translate
                tvAnswerOption4.text = question.variants[3].translate
            }
            linearLayout1.setOnClickListener {
                if (trainer.checkAnswer(0)) {
                    markCorrectAnswer(linearLayout1, tvVariantNumber1, tvAnswerOption1)
                    showResultInConstraint(true)
                } else {
                    markWrongAnswer(linearLayout1, tvVariantNumber1, tvAnswerOption1)
                    showResultInConstraint(false)
                }
            }

            linearLayout2.setOnClickListener {
                if (trainer.checkAnswer(1)) {
                    markCorrectAnswer(linearLayout2, tvVariantNumber2, tvAnswerOption2)
                    showResultInConstraint(true)
                } else {
                    markWrongAnswer(linearLayout2, tvVariantNumber2, tvAnswerOption2)
                    showResultInConstraint(false)
                }
            }

            linearLayout3.setOnClickListener {
                if (trainer.checkAnswer(2)) {
                    markCorrectAnswer(linearLayout3, tvVariantNumber3, tvAnswerOption3)
                    showResultInConstraint(true)
                } else {
                    markWrongAnswer(linearLayout3, tvVariantNumber3, tvAnswerOption3)
                    showResultInConstraint(false)
                }
            }

            linearLayout4.setOnClickListener {
                if (trainer.checkAnswer(3)) {
                    markCorrectAnswer(linearLayout4, tvVariantNumber4, tvAnswerOption4)
                    showResultInConstraint(true)
                } else {
                    markWrongAnswer(linearLayout4, tvVariantNumber4, tvAnswerOption4)
                    showResultInConstraint(false)
                }
            }
        }
    }

    private fun markWrongAnswer(
        linearLayout: LinearLayout,
        tvVariantNumber: TextView,
        tvAnswerOption: TextView
    ) {
        with(binding) {
            linearLayout.background = ContextCompat.getDrawable(
                this@MainActivity,
                R.drawable.red_shape_layout
            )

            tvVariantNumber.setTextColor(Color.WHITE)
            tvVariantNumber.background = ContextCompat.getDrawable(
                this@MainActivity,
                R.drawable.red_box_filled
            )

            tvAnswerOption.setTextColor(
                ContextCompat.getColor(
                    this@MainActivity,
                    R.color.redWrongAnswer
                )
            )
        }
    }

    private fun markCorrectAnswer(
        linearLayout: LinearLayout,
        tvVariantNumber: TextView,
        tvAnswerOption: TextView
    ) {
        with(binding) {
            linearLayout.background = ContextCompat.getDrawable(
                this@MainActivity,
                R.drawable.green_shape_layout
            )

            tvVariantNumber.setTextColor(Color.WHITE)
            tvVariantNumber.background = ContextCompat.getDrawable(
                this@MainActivity,
                R.drawable.green_box_filled
            )

            tvAnswerOption.setTextColor(
                ContextCompat.getColor(
                    this@MainActivity,
                    R.color.greenCorrectAnswer
                )
            )
        }
    }

    private fun markNeutralState(
        linearLayout: LinearLayout,
        tvVariantNumber: TextView,
        tvAnswerOption: TextView
    ) {
        with(binding) {
            linearLayout.background = ContextCompat.getDrawable(
                this@MainActivity, R.drawable.rounded_corners_whole_layout
            )

            tvVariantNumber.setTextColor(
                ContextCompat.getColor(
                    this@MainActivity,
                    R.color.TextViewLayoutTextColor
                )
            )
            tvVariantNumber.setBackgroundColor(
                ContextCompat.getColor(
                    this@MainActivity,
                    R.color.white
                )
            )

            tvAnswerOption.setTextColor(
                ContextCompat.getColor(
                    this@MainActivity,
                    R.color.TextViewLayoutTextColor
                )
            )

            constraintLayoutAnswerCorrectnessField.isVisible = false
            btnSkip.isVisible = true
        }
    }

    private fun showResultInConstraint(correctness: Boolean) {
        val color: Int
        val iv: Drawable?
        val tv: String
        if (correctness) {
            color = ContextCompat.getColor(this@MainActivity, R.color.greenCorrectAnswer)
            iv = ContextCompat.getDrawable(this@MainActivity, R.drawable.ic_correct)
            tv = "Correct!"
        } else {
            color = ContextCompat.getColor(this@MainActivity, R.color.redWrongAnswer)
            iv = ContextCompat.getDrawable(this@MainActivity, R.drawable.ic_wrong)
            tv = "Wrong!"
        }
        with(binding) {
            btnSkip.isVisible = false

            constraintLayoutAnswerCorrectnessField.setBackgroundColor(color)
            ivLikeOrDislike.setImageDrawable(iv)
            tvCorrectOrIncorrect.text = tv
            btnContinue.setTextColor(color)

            constraintLayoutAnswerCorrectnessField.isVisible = true
        }
    }
}