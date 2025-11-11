package com.myslambook.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Slambook(
    val id: String,
    val name: String, // Name of the Slambook
    val tagline: String, // Tagline of the Slambook
    val createdDate: String,
    val entries: MutableList<SlambookEntry> = mutableListOf()
) : Parcelable

/**
 * Represents an individual entry in a slambook (a person's submission)
 */
@Parcelize
data class SlambookEntry(
    var id: String = "",
    var avatarId: Int = 0, // Drawable resource ID for avatar

    // Basic Information
    var firstName: String = "",
    var lastName: String = "",
    var nickname: String = "",

    // Personal Details
    var gender: String = "",
    var age: Int = 0,
    var birthDate: String = "", // Formatted date string
    var weight: String = "",
    var height: String = "",

    // Contact Information
    var email: String = "",
    var phone: String = "",
    var address: String = "",

    // Social Media Links
    var facebookLink: String = "",
    var instagramLink: String = "",
    var twitterLink: String = "",

    // Hobbies, Questions, and Favorites (NEW FIELDS - these reference your existing data classes)
    var hobbies: List<Hobby> = emptyList(),
    var questions: List<Question> = emptyList(),
    var favorites: List<Favorite> = emptyList(),

    // Metadata
    var timestamp: Long = 0L
) : Parcelable {
    // Helper function to get full name
    fun getFullName(): String = "$firstName $lastName".trim()

    // Helper function to get age as string
    fun getAgeString(): String = if (age > 0) age.toString() else ""

    // Inside SlambookEntry class
    fun getFormattedBirthDate(): String? {
        if (birthDate.isEmpty()) return null

        return try {
            // If birthDate is stored as "yyyy-MM-dd"
            val inputFormat = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault())
            val outputFormat = java.text.SimpleDateFormat("MMMM d, yyyy", java.util.Locale.getDefault())
            val date = inputFormat.parse(birthDate)
            outputFormat.format(date!!)
        } catch (e: Exception) {
            // If parsing fails, return the raw value instead
            birthDate
        }
    }

}