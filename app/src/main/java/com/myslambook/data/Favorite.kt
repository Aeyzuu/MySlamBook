package com.myslambook.data
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Favorite(
    val category: String,
    val items: MutableList<String> = mutableListOf()
): Parcelable