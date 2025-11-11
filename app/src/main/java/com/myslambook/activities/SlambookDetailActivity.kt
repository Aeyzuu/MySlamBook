package com.myslambook.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.myslambook.adapters.SlambookEntryAdapter
import com.myslambook.data.Slambook
import com.myslambook.data.SlambookManager
import com.myslambook.databinding.ActivitySlambookDetailBinding

class SlambookDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySlambookDetailBinding
    private lateinit var adapter: SlambookEntryAdapter
    private lateinit var slambook: Slambook

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySlambookDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        slambook = intent.getParcelableExtra("slambook") ?: run {
            finish()
            return
        }

        setupToolbar()
        setupUI()
        setupRecyclerView()
        setupClickListeners()
    }

    override fun onResume() {
        super.onResume()
        loadEntries()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun setupUI() {
        binding.tvSlambookName.text = slambook.name
        binding.tvSlambookTagline.text = slambook.tagline
        binding.tvCreatedDate.text = "Created on ${slambook.createdDate}"
    }

    private fun setupRecyclerView() {
        adapter = SlambookEntryAdapter { entry ->
            val intent = Intent(this, EntryDetailsActivity::class.java).apply {
                putExtra("entry", entry)
                putExtra("slambookName", slambook.name)
            }
            startActivity(intent)
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun setupClickListeners() {
        binding.fabAddEntry.setOnClickListener {
            val intent = Intent(this, PersonalDetailsActivity::class.java).apply {
                putExtra("slambookId", slambook.id)
                putExtra("slambookName", slambook.name)
            }
            startActivity(intent)
        }
    }

    private fun loadEntries() {
        val entries = SlambookManager.getAllEntriesFromSlambook(slambook.id)

        if (entries.isEmpty()) {
            binding.recyclerView.visibility = View.GONE
            binding.emptyView.visibility = View.VISIBLE
        } else {
            binding.recyclerView.visibility = View.VISIBLE
            binding.emptyView.visibility = View.GONE
            adapter.submitList(entries)
            binding.tvEntryCount.text = "${entries.size} ${if (entries.size == 1) "entry" else "entries"}"
        }
    }
}