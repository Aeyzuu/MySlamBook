package com.myslambook.activities

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.myslambook.databinding.ActivityPersonalDetails3Binding
import com.myslambook.utils.ProgressDialog
import com.myslambook.data.SlambookEntry
import com.myslambook.data.SlambookManager

class PersonalDetails3Activity : AppCompatActivity() {

    private lateinit var binding: ActivityPersonalDetails3Binding
    private lateinit var progressDialog: ProgressDialog
    private lateinit var slambookEntry: SlambookEntry
    private var slambookId: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPersonalDetails3Binding.inflate(layoutInflater)
        setContentView(binding.root)

        // Retrieve SlambookEntry passed from the previous activity
        slambookEntry = intent.getParcelableExtra("slambookEntry") ?: SlambookEntry()

        // Retrieve slambookId for saving
        slambookId = intent.getStringExtra("slambookId") ?: ""

        // Set dynamic welcome message
        binding.titleText.text = "Hello ${slambookEntry.firstName}!"

        // Initialize ProgressDialog
        progressDialog = ProgressDialog(this)

        // Restore previous input if coming back
        restorePreviousInput()

        // Set up button listeners
        binding.continueButton.setOnClickListener { validateInputs() }
        binding.backButton.setOnClickListener { navigateBack() }
    }

    private fun restorePreviousInput() {
        if (slambookEntry.email.isNotEmpty()) {
            binding.emailInput.setText(slambookEntry.email)
        }
        if (slambookEntry.phone.isNotEmpty()) {
            binding.phoneInput.setText(slambookEntry.phone)
        }
        if (slambookEntry.address.isNotEmpty()) {
            binding.addressInput.setText(slambookEntry.address)
        }
    }

    private fun validateInputs() {
        val email = binding.emailInput.text.toString().trim()
        val phone = binding.phoneInput.text.toString().trim()
        val address = binding.addressInput.text.toString().trim()

        // Validate input fields
        when {
            email.isEmpty() -> {
                binding.emailInput.error = "Email is required"
                return
            }
            email != email.lowercase() -> {
                binding.emailInput.error = "Email must be in lowercase"
                return
            }
            !isValidEmail(email) -> {
                binding.emailInput.error = "Please enter a valid email address"
                return
            }
            phone.isEmpty() -> {
                binding.phoneInput.error = "Phone is required"
                return
            }
            !isValidPhilippinePhone(phone) -> {
                binding.phoneInput.error = "Please enter a valid Philippine mobile number (09XXXXXXXXX or +639XXXXXXXXX)"
                return
            }
            address.isEmpty() -> {
                binding.addressInput.error = "Address is required"
                return
            }
        }

        // Save the inputs to SlambookEntry
        slambookEntry.email = email
        slambookEntry.phone = normalizePhilippinePhone(phone)
        slambookEntry.address = address

        // Generate ID if not set
        if (slambookEntry.id.isEmpty()) {
            slambookEntry.id = SlambookManager.generateId()
        }

        // Proceed to next step
        proceedToHobbies()
    }

    private fun isValidEmail(email: String): Boolean {
        val emailPattern = "[a-z0-9._-]+@[a-z]+\\.+[a-z]+"
        return email.matches(emailPattern.toRegex())
    }

    /**
     * Validates Philippine phone numbers
     * Accepts formats:
     * - 09XXXXXXXXX (11 digits starting with 09)
     * - +639XXXXXXXXX (with country code)
     * - 639XXXXXXXXX (country code without +)
     */
    private fun isValidPhilippinePhone(phone: String): Boolean {
        // Remove spaces, dashes, and other formatting characters
        val cleanPhone = phone.replace(Regex("[\\s-()]"), "")

        return when {
            // Format: 09XXXXXXXXX (11 digits)
            cleanPhone.matches(Regex("^09\\d{9}$")) -> true
            // Format: +639XXXXXXXXX
            cleanPhone.matches(Regex("^\\+639\\d{9}$")) -> true
            // Format: 639XXXXXXXXX (without +)
            cleanPhone.matches(Regex("^639\\d{9}$")) -> true
            else -> false
        }
    }

    /**
     * Normalizes Philippine phone number to 11-digit format starting with 0
     * Converts +639XXXXXXXXX or 639XXXXXXXXX to 09XXXXXXXXX
     */
    private fun normalizePhilippinePhone(phone: String): String {
        // Remove spaces, dashes, and other formatting characters
        val cleanPhone = phone.replace(Regex("[\\s-()]"), "")

        return when {
            // Already in correct format (09XXXXXXXXX)
            cleanPhone.matches(Regex("^09\\d{9}$")) -> cleanPhone
            // Convert +639XXXXXXXXX to 09XXXXXXXXX
            cleanPhone.matches(Regex("^\\+639\\d{9}$")) -> "0" + cleanPhone.substring(3)
            // Convert 639XXXXXXXXX to 09XXXXXXXXX
            cleanPhone.matches(Regex("^639\\d{9}$")) -> "0" + cleanPhone.substring(2)
            else -> cleanPhone // Return as-is if format is unexpected
        }
    }

    private fun proceedToHobbies() {
        progressDialog.show(ProgressDialog.DialogType.PROGRESS, "Saving your details...")

        Handler(Looper.getMainLooper()).postDelayed({
            progressDialog.dismiss()

            // Navigate to HobbiesActivity
            val intent = Intent(this, HobbiesActivity::class.java)
            intent.putExtra("slambookEntry", slambookEntry)
            intent.putExtra("slambookId", slambookId)
            startActivity(intent)
        }, 2000)
    }

    private fun navigateBack() {
        val intent = Intent(this, PersonalDetails2Activity::class.java).apply {
            putExtra("slambookEntry", slambookEntry)
            putExtra("slambookId", slambookId)
        }
        startActivity(intent)
        finish()
    }

    private fun saveSlambookAndFinish() {
        // Generate ID if not set
        if (slambookEntry.id.isEmpty()) {
            slambookEntry.id = SlambookManager.generateId()
        }

        // Set timestamp
        slambookEntry.timestamp = System.currentTimeMillis()

        // Add the completed entry to the specific slambook
        SlambookManager.addEntryToSlambook(slambookId, slambookEntry)

        // Show progress dialog
        progressDialog.show(ProgressDialog.DialogType.PROGRESS, "Finalizing...")

        // Simulate saving process
        Handler(Looper.getMainLooper()).postDelayed({
            progressDialog.dismiss()

            // Show success message
            Toast.makeText(this, "Entry added successfully!", Toast.LENGTH_SHORT).show()

            // Navigate back - finish all activities in the flow
            finish()
        }, 2000)
    }
}