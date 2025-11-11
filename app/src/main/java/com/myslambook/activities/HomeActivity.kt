package com.myslambook.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.myslambook.databinding.ActivityHomeBinding

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.btnCreateSlambook.setOnClickListener {
            val intent = Intent(this, CreateSlambookActivity::class.java)
            startActivity(intent)
        }

        binding.btnViewSlambooks.setOnClickListener {
            val intent = Intent(this, ViewSlambooksActivity::class.java)
            startActivity(intent)
        }
    }
}