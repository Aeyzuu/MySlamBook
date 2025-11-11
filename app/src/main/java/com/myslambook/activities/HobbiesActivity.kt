package com.myslambook.activities

import android.content.Intent
import android.graphics.Rect
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.myslambook.adapters.HobbiesAdapter
import com.myslambook.data.SlambookEntry
import com.myslambook.databinding.ActivityHobbiesBinding
import com.myslambook.utils.ProgressDialog
import com.myslambook.fragments.AddHobbyDialogFragment

class HobbiesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHobbiesBinding
    private val hobbiesAdapter: HobbiesAdapter by lazy {
        HobbiesAdapter(mutableListOf())
    }
    private lateinit var progressDialog: ProgressDialog
    private lateinit var slambookEntry: SlambookEntry
    private var slambookId: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHobbiesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Retrieve data from previous activity
        slambookEntry = intent.getParcelableExtra("slambookEntry") ?: SlambookEntry()
        slambookId = intent.getStringExtra("slambookId") ?: ""

        // Initialize progress dialog
        progressDialog = ProgressDialog(this)

        setupRecyclerView()
        setupAddHobbyButton()
        setupProceedButton()

        // Set initial state of the Proceed button
        updateProceedButtonState()
    }

    private fun setupRecyclerView() {
        binding.hobbiesRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@HobbiesActivity)
            adapter = hobbiesAdapter

            // Add spacing between items
            addItemDecoration(object : RecyclerView.ItemDecoration() {
                override fun getItemOffsets(outRect: Rect, view: View, parent: RecyclerView, state: RecyclerView.State) {
                    outRect.top = 16 // Spacing in dp
                    outRect.bottom = 16
                }
            })
        }

        // Observe adapter data changes to update Proceed button state
        hobbiesAdapter.registerAdapterDataObserver(object : RecyclerView.AdapterDataObserver() {
            override fun onChanged() {
                super.onChanged()
                updateProceedButtonState()
            }

            override fun onItemRangeInserted(positionStart: Int, itemCount: Int) {
                super.onItemRangeInserted(positionStart, itemCount)
                updateProceedButtonState()
            }

            override fun onItemRangeRemoved(positionStart: Int, itemCount: Int) {
                super.onItemRangeRemoved(positionStart, itemCount)
                updateProceedButtonState()
            }
        })
    }

    private fun setupAddHobbyButton() {
        binding.addHobbyButton.setOnClickListener {
            showAddHobbyDialog()
        }
    }

    private fun setupProceedButton() {
        binding.proceedButton.setOnClickListener {
            if (hobbiesAdapter.getCurrentHobbies().isNotEmpty()) {
                showProgressDialogAndProceed()
            }
        }
    }

    private fun showAddHobbyDialog() {
        val addHobbyDialog = AddHobbyDialogFragment.newInstance { newHobby ->
            hobbiesAdapter.addHobby(newHobby) // Add the new hobby (Hobby object) to the RecyclerView
        }
        addHobbyDialog.show(supportFragmentManager, AddHobbyDialogFragment.TAG)
    }

    private fun updateProceedButtonState() {
        val hasHobbies = hobbiesAdapter.getCurrentHobbies().isNotEmpty()

        binding.proceedButton.apply {
            isEnabled = hasHobbies
            alpha = if (hasHobbies) 1f else 0.5f // Adjust transparency
        }
    }

    private fun showProgressDialogAndProceed() {
        progressDialog.show(ProgressDialog.DialogType.PROGRESS, "Saving your hobbies...")

        binding.proceedButton.isEnabled = false // Prevent multiple clicks
        binding.proceedButton.alpha = 0.5f

        // Save hobbies to slambookEntry
        slambookEntry.hobbies = hobbiesAdapter.getCurrentHobbies()

        // Simulate a delay for saving hobbies
        binding.proceedButton.postDelayed({
            progressDialog.dismiss()

            // Navigate to QuestionsActivity
            val intent = Intent(this, QuestionsActivity::class.java)
            intent.putExtra("slambookEntry", slambookEntry)
            intent.putExtra("slambookId", slambookId)
            startActivity(intent)
            finish() // Close this activity
        }, 2000) // 2-second delay
    }
}