package com.myslambook.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.myslambook.data.Question
import com.myslambook.databinding.ItemQuestionAnswerBinding

class QuestionAnswerAdapter(
    private val questions: List<Question>
) : RecyclerView.Adapter<QuestionAnswerAdapter.QuestionAnswerViewHolder>() {

    inner class QuestionAnswerViewHolder(
        private val binding: ItemQuestionAnswerBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(question: Question) {
            binding.questionTextView.text = question.questionText
            binding.answerTextView.text = question.answerText.ifEmpty { "Not answered" }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): QuestionAnswerViewHolder {
        val binding = ItemQuestionAnswerBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return QuestionAnswerViewHolder(binding)
    }

    override fun onBindViewHolder(holder: QuestionAnswerViewHolder, position: Int) {
        holder.bind(questions[position])
    }

    override fun getItemCount(): Int = questions.size
}