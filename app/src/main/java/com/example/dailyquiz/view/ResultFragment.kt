package com.example.dailyquiz.view

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.dailyquiz.R
import com.example.dailyquiz.databinding.ActivityResultBinding

class ResultFragment : Fragment(R.layout.activity_result) {
    private lateinit var binding: ActivityResultBinding

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = ActivityResultBinding.bind(view)

        val score = arguments?.getInt("score") ?: 0
        setStars(score)
        setResultText(score)

        binding.restartButton.setOnClickListener {
            findNavController().popBackStack(R.id.quizFragment, false)
        }
    }

    private fun setStars(score: Int) {
        val stars = listOf(
            binding.star1,
            binding.star2,
            binding.star3,
            binding.star4,
            binding.star5
        )
        stars.forEachIndexed { index, star ->
            star.setImageResource(
                if (index < score) R.drawable.ic_star_full
                else R.drawable.ic_star_empty
            )
        }
    }

    private fun setResultText(score: Int) {
        val (title, subtitle) = when (score) {
            5 -> "Идеально!" to "5/5 — вы ответили на всё правильно. Это блестящий результат!"
            4 -> "Почти идеально!" to "4/5 — очень близко к совершенству. Ещё один шаг!"
            3 -> "Хороший результат!" to "3/5 — вы на верном пути. Продолжайте тренироваться!"
            2 -> "Есть над чем поработать" to "2/5 — не расстраивайтесь, попробуйте ещё раз!"
            1 -> "Сложный вопрос?" to "1/5 — иногда просто не ваш день. Следующая попытка будет лучше!"
            else -> "Бывает и так!" to "0/5 — не отчаивайтесь. Начните заново и удивите себя!"
        }
        binding.congratsText.text = "$title\n$subtitle"
    }
}
