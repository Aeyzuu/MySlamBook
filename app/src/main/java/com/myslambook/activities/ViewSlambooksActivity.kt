package com.myslambook.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.myslambook.adapters.SlambookAdapter
import com.myslambook.data.SlambookManager
import com.myslambook.databinding.ActivityViewSlambooksBinding

class ViewSlambooksActivity : AppCompatActivity() {

    private lateinit var binding: ActivityViewSlambooksBinding
    private lateinit var adapter: SlambookAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityViewSlambooksBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerView()
    }

    override fun onResume() {
        super.onResume()
        loadSlambooks()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun setupRecyclerView() {
        adapter = SlambookAdapter { slambook ->
            val intent = Intent(this, SlambookDetailActivity::class.java).apply {
                putExtra("slambook", slambook)
            }
            startActivity(intent)
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun loadSlambooks() {
        val slambooks = SlambookManager.getAllSlambooks()

        if (slambooks.isEmpty()) {
            binding.recyclerView.visibility = View.GONE
            binding.emptyView.visibility = View.VISIBLE
        } else {
            binding.recyclerView.visibility = View.VISIBLE
            binding.emptyView.visibility = View.GONE
            adapter.submitList(slambooks)
        }
    }
}