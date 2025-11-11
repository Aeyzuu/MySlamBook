package com.myslambook.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Question(
    val questionText: String,
    val answerText: String
) : Parcelable

@Parcelize
data class QuestionAnswer(
    val question: String,
    val answer: String
) : Parcelable