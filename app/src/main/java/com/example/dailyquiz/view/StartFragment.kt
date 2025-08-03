package com.example.dailyquiz.view

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.dailyquiz.R
import com.example.dailyquiz.databinding.ActivityStartQuizBinding

class StartFragment : Fragment(R.layout.activity_start_quiz) {
    private lateinit var binding: ActivityStartQuizBinding

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = ActivityStartQuizBinding.bind(view)

        binding.startQuizButton.setOnClickListener {
            findNavController().navigate(R.id.action_startFragment_to_quizFragment)
        }
    }
}
