package com.example.dailyquiz.view

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import com.example.dailyquiz.R
import com.example.dailyquiz.databinding.QuizQuestionFragmentBinding
import com.example.dailyquiz.viewmodel.QuizViewModel

class QuizFragment : Fragment(R.layout.quiz_question_fragment) {
    private val viewModel: QuizViewModel by viewModels()
    private lateinit var binding: QuizQuestionFragmentBinding

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = QuizQuestionFragmentBinding.bind(view)

        viewModel.fetchQuestions()

        viewModel.currentQuestionIndex.observe(viewLifecycleOwner, Observer { index ->
            viewModel.questions.value?.getOrNull(index)?.let { question ->
                binding.questionTextView.text = question.question
                binding.questionNumberTextView.text = "Вопрос ${index + 1}/5"
                val options = listOf(question.correctAnswer) + question.incorrectAnswers
                options.shuffled().forEachIndexed { i, option ->
                    when (i) {
                        0 -> binding.option1RadioButton.text = option
                        1 -> binding.option2RadioButton.text = option
                        2 -> binding.option3RadioButton.text = option
                        3 -> binding.option4RadioButton.text = option
                    }
                }
                binding.optionsRadioGroup.clearCheck()
            }
        })

        binding.submitButton.setOnClickListener {
            val selectedId = binding.optionsRadioGroup.checkedRadioButtonId
            if (selectedId != -1) {
                val selectedOption = when (selectedId) {
                    R.id.option1RadioButton -> binding.option1RadioButton.text.toString()
                    R.id.option2RadioButton -> binding.option2RadioButton.text.toString()
                    R.id.option3RadioButton -> binding.option3RadioButton.text.toString()
                    else -> binding.option4RadioButton.text.toString()
                }
                viewModel.checkAnswer(selectedOption)
            }
        }

        viewModel.isQuizFinished.observe(viewLifecycleOwner, Observer { isFinished ->
            if (isFinished) {
                findNavController().navigate(
                    R.id.action_quizFragment_to_resultFragment,
                    Bundle().apply { putInt("score", viewModel.score.value ?: 0) }
                )
            }
        })
    }
}
