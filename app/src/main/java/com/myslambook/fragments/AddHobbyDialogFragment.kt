package com.myslambook.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.myslambook.data.Hobby
import com.myslambook.databinding.DialogAddHobbyBinding

class AddHobbyDialogFragment : DialogFragment() {

    private var _binding: DialogAddHobbyBinding? = null
    private val binding get() = _binding!!
    private var onHobbyAdded: ((Hobby) -> Unit)? = null

    companion object {
        const val TAG = "AddHobbyDialogFragment"

        fun newInstance(onHobbyAdded: (Hobby) -> Unit): AddHobbyDialogFragment {
            return AddHobbyDialogFragment().apply {
                this.onHobbyAdded = onHobbyAdded
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DialogAddHobbyBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        // Handle Add button click
        binding.addButton.setOnClickListener {
            val hobbyText = binding.hobbyInput.text.toString().trim()

            if (hobbyText.isEmpty()) {
                Toast.makeText(requireContext(), "Please enter a hobby", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Create Hobby object and notify parent activity
            val hobby = Hobby(name = hobbyText)
            onHobbyAdded?.invoke(hobby)
            dismiss()
        }

        // Handle Cancel button click
        binding.cancelButton.setOnClickListener {
            dismiss()
        }
    }

    override fun onStart() {
        super.onStart()
        // Set dialog width to match parent with margins
        dialog?.window?.setLayout(
            (resources.displayMetrics.widthPixels * 0.9).toInt(),
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}