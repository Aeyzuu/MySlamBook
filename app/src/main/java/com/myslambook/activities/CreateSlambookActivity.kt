package com.myslambook.activities

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.myslambook.data.Slambook
import com.myslambook.data.SlambookManager
import com.myslambook.databinding.ActivityCreateSlambookBinding
import java.text.SimpleDateFormat
import java.util.*

class CreateSlambookActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCreateSlambookBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCreateSlambookBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupClickListeners()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun setupClickListeners() {
        binding.btnCreateSlambook.setOnClickListener {
            createSlambook()
        }
    }

    private fun createSlambook() {
        val name = binding.etSlambookName.text.toString().trim()
        val tagline = binding.etSlambookTagline.text.toString().trim()

        if (name.isEmpty()) {
            binding.etSlambookName.error = "Please enter slambook name"
            return
        }

        if (tagline.isEmpty()) {
            binding.etSlambookTagline.error = "Please enter tagline"
            return
        }

        val id = SlambookManager.generateId()
        val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
        val currentDate = dateFormat.format(Date())

        val newSlambook = Slambook(
            id = id,
            name = name,
            tagline = tagline,
            createdDate = currentDate,
            entries = mutableListOf()
        )

        SlambookManager.addSlambook(newSlambook)

        Toast.makeText(this, "Slambook created successfully!", Toast.LENGTH_SHORT).show()
        finish()
    }
}