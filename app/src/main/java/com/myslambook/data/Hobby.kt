package com.myslambook.data
import android.os.Parcelable
import kotlinx.parcelize.Parcelize
@Parcelize
data class Hobby(
    val name: String,
    val iconResId: Int = 0,
    val id: String = System.currentTimeMillis().toString()
) : Parcelable