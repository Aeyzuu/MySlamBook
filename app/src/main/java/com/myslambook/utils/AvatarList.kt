package com.myslambook.utils

import com.myslambook.R

object AvatarList {
    val avatars = listOf(
        R.drawable.avatar_1,
        R.drawable.avatar_2,
        R.drawable.avatar_3,
        R.drawable.avatar_4,
        R.drawable.avatar_5,
        R.drawable.avatar_6,
    )

    fun getRandomAvatar(): Int {
        return avatars.random()
    }
}