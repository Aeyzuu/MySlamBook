package com.myslambook.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.myslambook.R
import com.myslambook.databinding.ActivityPersonalDetails2Binding
import com.myslambook.data.SlambookEntry
import java.util.*

class PersonalDetails2Activity : AppCompatActivity() {

    private lateinit var binding: ActivityPersonalDetails2Binding
    private lateinit var slambookEntry: SlambookEntry
    private var selectedGender: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPersonalDetails2Binding.inflate(layoutInflater)
        setContentView(binding.root)

        slambookEntry = intent.getParcelableExtra("slambookEntry") ?: SlambookEntry()

        binding.titleText.text = "Hello ${slambookEntry.firstName}!"

        setupSpinners()
        setupGenderSelection()
        restorePreviousInput()

        binding.continueButton.setOnClickListener { validateInputs() }
        binding.backButton.setOnClickListener { navigateBack() }
    }

    private fun setupSpinners() {
        val currentYear = Calendar.getInstance().get(Calendar.YEAR)
        val years = (1900..currentYear).reversed().toList().map { it.toString() }
        val months = listOf(
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
        )
        val days = (1..31).toList().map { it.toString() }

        // Year Spinner
        val yearAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, years)
        yearAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.yearSpinner.adapter = yearAdapter

        // Month Spinner
        val monthAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, months)
        monthAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.monthSpinner.adapter = monthAdapter

        // Day Spinner
        val dayAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, days)
        dayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.daySpinner.adapter = dayAdapter

        val onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                calculateAge()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        binding.yearSpinner.onItemSelectedListener = onItemSelectedListener
        binding.monthSpinner.onItemSelectedListener = onItemSelectedListener
        binding.daySpinner.onItemSelectedListener = onItemSelectedListener
    }

    private fun restorePreviousInput() {
        // Restore gender selection
        if (slambookEntry.gender.isNotEmpty()) {
            selectGender(slambookEntry.gender)
        }

        // Restore birthdate if available
        if (slambookEntry.birthDate.isNotEmpty()) {
            val parts = slambookEntry.birthDate.split("-")
            if (parts.size == 3) {
                val year = parts[0]
                val month = parts[1].toInt() - 1 // Month is 0-indexed in spinner
                val day = parts[2]

                // Set spinner selections
                val yearAdapter = binding.yearSpinner.adapter as ArrayAdapter<String>
                val yearPosition = yearAdapter.getPosition(year)
                if (yearPosition >= 0) {
                    binding.yearSpinner.setSelection(yearPosition)
                }

                binding.monthSpinner.setSelection(month)

                val dayAdapter = binding.daySpinner.adapter as ArrayAdapter<String>
                val dayPosition = dayAdapter.getPosition(day)
                if (dayPosition >= 0) {
                    binding.daySpinner.setSelection(dayPosition)
                }
            }
        }

        // Restore weight and height
        if (slambookEntry.weight.isNotEmpty()) {
            binding.weightInput.setText(slambookEntry.weight)
        }
        if (slambookEntry.height.isNotEmpty()) {
            binding.heightInput.setText(slambookEntry.height)
        }
        if (slambookEntry.age > 0) {
            binding.ageInput.setText(slambookEntry.age.toString())
        }
    }

    private fun setupGenderSelection() {
        binding.maleContainer.setOnClickListener {
            selectGender("Male")
        }
        binding.femaleContainer.setOnClickListener {
            selectGender("Female")
        }
    }

    private fun selectGender(gender: String) {
        selectedGender = gender
        slambookEntry.gender = gender
        binding.maleContainer.setBackgroundResource(
            if (gender == "Male") R.drawable.gender_male_selected_background else R.drawable.gender_container_background
        )
        binding.femaleContainer.setBackgroundResource(
            if (gender == "Female") R.drawable.gender_female_selected_background else R.drawable.gender_container_background
        )
    }

    private fun calculateAge() {
        val selectedYear = binding.yearSpinner.selectedItem.toString().toIntOrNull()
        val selectedMonth = binding.monthSpinner.selectedItemPosition + 1
        val selectedDay = binding.daySpinner.selectedItem.toString().toIntOrNull()

        if (selectedYear != null && selectedDay != null) {
            val calendar = Calendar.getInstance()
            val currentYear = calendar.get(Calendar.YEAR)
            val currentMonth = calendar.get(Calendar.MONTH) + 1
            val currentDay = calendar.get(Calendar.DAY_OF_MONTH)

            var age = currentYear - selectedYear
            if (currentMonth < selectedMonth || (currentMonth == selectedMonth && currentDay < selectedDay)) {
                age--
            }

            slambookEntry.birthDate = String.format("%04d-%02d-%02d", selectedYear, selectedMonth, selectedDay)
            slambookEntry.age = age
            binding.ageInput.setText(age.toString())
        }
    }

    private fun validateInputs() {
        val weight = binding.weightInput.text.toString().trim()
        val height = binding.heightInput.text.toString().trim()

        if (selectedGender == null) {
            showErrorDialog("Please select a gender.")
            return
        }
        if (weight.isEmpty()) {
            binding.weightInput.error = "Weight is required"
            return
        }
        if (height.isEmpty()) {
            binding.heightInput.error = "Height is required"
            return
        }
        if (binding.ageInput.text.isNullOrEmpty()) {
            showErrorDialog("Please select a valid birthdate to calculate age.")
            return
        }

        slambookEntry.weight = weight
        slambookEntry.height = height
        proceedToNextStep()
    }

    private fun proceedToNextStep() {
        val intent = Intent(this, PersonalDetails3Activity::class.java).apply {
            putExtra("slambookEntry", slambookEntry)
            putExtra("slambookId", getIntent().getStringExtra("slambookId"))
        }
        startActivity(intent)
    }

    private fun navigateBack() {
        val intent = Intent(this, PersonalDetailsActivity::class.java).apply {
            putExtra("slambookEntry", slambookEntry)
            putExtra("slambookId", getIntent().getStringExtra("slambookId"))
        }
        startActivity(intent)
        finish()
    }

    private fun showErrorDialog(message: String) {
        android.widget.Toast.makeText(this, message, android.widget.Toast.LENGTH_SHORT).show()
    }
}