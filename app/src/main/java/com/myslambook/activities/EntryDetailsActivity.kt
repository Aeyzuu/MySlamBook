package com.myslambook.activities

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.myslambook.adapters.QuestionAnswerAdapter
import com.myslambook.data.SlambookEntry
import com.myslambook.databinding.ActivityEntryDetailsBinding

class EntryDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEntryDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEntryDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val entry = intent.getParcelableExtra<SlambookEntry>("entry") ?: run {
            finish()
            return
        }

        val slambookName = intent.getStringExtra("slambookName") ?: "Slambook"

        setupToolbar(slambookName)
        displayDetails(entry)
    }

    private fun setupToolbar(slambookName: String) {
        binding.toolbar.title = slambookName
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun displayDetails(entry: SlambookEntry) {
        with(binding) {
            // Avatar and Basic Info
            avatarImageView.setImageResource(entry.avatarId)
            nameTextView.text = entry.getFullName()
            nicknameTextView.text = "\"${entry.nickname}\""

            // Personal Details
            genderTextView.text = entry.gender.ifEmpty { "Not specified" }
            ageTextView.text = if (entry.age > 0) "${entry.age} years" else "Not specified"
            birthDateTextView.text = entry.getFormattedBirthDate() ?: "Not specified"

            // Physical Attributes
            weightTextView.text = if (entry.weight.isNotEmpty()) "${entry.weight} kg" else "Not specified"
            heightTextView.text = if (entry.height.isNotEmpty()) "${entry.height} cm" else "Not specified"

            // Contact Information
            emailTextView.text = entry.email.ifEmpty { "Not provided" }
            phoneTextView.text = entry.phone.ifEmpty { "Not provided" }
            addressTextView.text = entry.address.ifEmpty { "Not provided" }

            // Social Media Links - Show/Hide entire section if no links
            val hasSocialMedia = entry.facebookLink.isNotEmpty() ||
                    entry.instagramLink.isNotEmpty() ||
                    entry.twitterLink.isNotEmpty()

            if (hasSocialMedia) {
                socialMediaHeader.visibility = View.VISIBLE
                cardSocialMedia.visibility = View.VISIBLE

                // Show/Hide individual social media items
                if (entry.facebookLink.isNotEmpty()) {
                    facebookTextView.visibility = View.VISIBLE
                    facebookTextView.text = entry.facebookLink
                    dividerFacebook.visibility = View.VISIBLE
                } else {
                    facebookTextView.visibility = View.GONE
                    dividerFacebook.visibility = View.GONE
                }

                if (entry.instagramLink.isNotEmpty()) {
                    instagramTextView.visibility = View.VISIBLE
                    instagramTextView.text = entry.instagramLink
                    dividerInstagram.visibility = View.VISIBLE
                } else {
                    instagramTextView.visibility = View.GONE
                    dividerInstagram.visibility = View.GONE
                }

                if (entry.twitterLink.isNotEmpty()) {
                    twitterTextView.visibility = View.VISIBLE
                    twitterTextView.text = entry.twitterLink
                } else {
                    twitterTextView.visibility = View.GONE
                }
            } else {
                // Hide entire social media section if no links provided
                socialMediaHeader.visibility = View.GONE
                cardSocialMedia.visibility = View.GONE
            }

            // Hobbies Section
            if (entry.hobbies.isNotEmpty()) {
                hobbiesHeader.visibility = View.VISIBLE
                cardHobbies.visibility = View.VISIBLE
                // Assuming Hobby has a 'name' property - adjust if different
                hobbiesTextView.text = entry.hobbies.joinToString(", ") { it.name }
            } else {
                hobbiesHeader.visibility = View.GONE
                cardHobbies.visibility = View.GONE
            }

            // Favorites Section
            displayFavorites(entry)

            // Questions Section
            displayQuestions(entry)
        }
    }

    private fun displayFavorites(entry: SlambookEntry) {
        with(binding) {
            if (entry.favorites.isNotEmpty()) {
                favoritesHeader.visibility = View.VISIBLE
                cardFavorites.visibility = View.VISIBLE

                // Find favorites by category
                val moviesCategory = entry.favorites.find { it.category == "Movies" }
                val musicCategory = entry.favorites.find { it.category == "Music" }
                val colorsCategory = entry.favorites.find { it.category == "Colors" }
                val booksCategory = entry.favorites.find { it.category == "Books" }
                val sportsCategory = entry.favorites.find { it.category == "Sports" }

                // Movies
                if (moviesCategory != null && moviesCategory.items.isNotEmpty()) {
                    moviesSection.visibility = View.VISIBLE
                    favoriteMoviesTextView.text = moviesCategory.items.joinToString(", ")
                    dividerMovies.visibility = View.VISIBLE
                } else {
                    moviesSection.visibility = View.GONE
                    dividerMovies.visibility = View.GONE
                }

                // Music
                if (musicCategory != null && musicCategory.items.isNotEmpty()) {
                    musicSection.visibility = View.VISIBLE
                    favoriteMusicTextView.text = musicCategory.items.joinToString(", ")
                    dividerMusic.visibility = View.VISIBLE
                } else {
                    musicSection.visibility = View.GONE
                    dividerMusic.visibility = View.GONE
                }

                // Colors
                if (colorsCategory != null && colorsCategory.items.isNotEmpty()) {
                    colorsSection.visibility = View.VISIBLE
                    favoriteColorsTextView.text = colorsCategory.items.joinToString(", ")
                    dividerColors.visibility = View.VISIBLE
                } else {
                    colorsSection.visibility = View.GONE
                    dividerColors.visibility = View.GONE
                }

                // Books
                if (booksCategory != null && booksCategory.items.isNotEmpty()) {
                    booksSection.visibility = View.VISIBLE
                    favoriteBooksTextView.text = booksCategory.items.joinToString(", ")
                    dividerBooks.visibility = View.VISIBLE
                } else {
                    booksSection.visibility = View.GONE
                    dividerBooks.visibility = View.GONE
                }

                // Sports
                if (sportsCategory != null && sportsCategory.items.isNotEmpty()) {
                    sportsSection.visibility = View.VISIBLE
                    favoriteSportsTextView.text = sportsCategory.items.joinToString(", ")
                } else {
                    sportsSection.visibility = View.GONE
                }
            } else {
                favoritesHeader.visibility = View.GONE
                cardFavorites.visibility = View.GONE
            }
        }
    }

    private fun displayQuestions(entry: SlambookEntry) {
        with(binding) {
            if (entry.questions.isNotEmpty()) {
                questionsHeader.visibility = View.VISIBLE
                questionsRecyclerView.visibility = View.VISIBLE

                // Setup RecyclerView
                questionsRecyclerView.layoutManager = LinearLayoutManager(this@EntryDetailsActivity)
                questionsRecyclerView.adapter = QuestionAnswerAdapter(entry.questions)
            } else {
                questionsHeader.visibility = View.GONE
                questionsRecyclerView.visibility = View.GONE
            }
        }
    }
}