package com.myslambook.fragments

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.myslambook.databinding.DialogAddQuestionBinding

class AddQuestionDialogFragment : DialogFragment() {

    private var _binding: DialogAddQuestionBinding? = null
    private val binding get() = _binding!!

    private var onQuestionAdded: ((question: String, answer: String) -> Unit)? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DialogAddQuestionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupDialog()
        setupClickListeners()
    }

    private fun setupDialog() {
        dialog?.window?.setBackgroundDrawableResource(android.R.color.transparent)
    }

    private fun setupClickListeners() {
        binding.btnCancel.setOnClickListener {
            dismiss()
        }

        binding.btnAdd.setOnClickListener {
            validateAndAddQuestion()
        }
    }

    private fun validateAndAddQuestion() {
        val question = binding.etQuestion.text.toString().trim()
        val answer = binding.etAnswer.text.toString().trim()

        when {
            question.isEmpty() -> {
                binding.tilQuestion.error = "Please enter a question"
                return
            }
            answer.isEmpty() -> {
                binding.tilAnswer.error = "Please enter an answer"
                return
            }
            else -> {
                binding.tilQuestion.error = null
                binding.tilAnswer.error = null

                onQuestionAdded?.invoke(question, answer)
                Toast.makeText(requireContext(), "Question added!", Toast.LENGTH_SHORT).show()
                dismiss()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val TAG = "AddQuestionDialog"

        fun newInstance(onQuestionAdded: (question: String, answer: String) -> Unit): AddQuestionDialogFragment {
            return AddQuestionDialogFragment().apply {
                this.onQuestionAdded = onQuestionAdded
            }
        }
    }
}