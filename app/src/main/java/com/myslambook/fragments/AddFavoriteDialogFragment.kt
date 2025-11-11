package com.myslambook.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.myslambook.R
import com.myslambook.data.Favorite
import com.myslambook.databinding.DialogAddFavoriteBinding

class AddFavoriteDialogFragment(
    private val favorite: Favorite,
    private val iconResId: Int,
    private val onItemAdded: (Favorite) -> Unit
) : DialogFragment() {

    private var _binding: DialogAddFavoriteBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DialogAddFavoriteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Set dialog title and icon
        binding.dialogTitle.text = "Add ${favorite.category}"
        binding.dialogIcon.setImageResource(iconResId)

        // Display existing items
        updateItemsList()

        // Handle Add button click
        binding.addButton.setOnClickListener {
            val itemText = binding.itemInput.text.toString().trim()

            if (itemText.isEmpty()) {
                Toast.makeText(requireContext(), "Please enter an item", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Check for duplicates
            if (favorite.items.contains(itemText)) {
                Toast.makeText(requireContext(), "Item already exists", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Add item to the favorite
            favorite.items.add(itemText)
            binding.itemInput.text?.clear()
            updateItemsList()

            // Notify parent activity
            onItemAdded(favorite)
        }

        // Handle Done button click
        binding.doneButton.setOnClickListener {
            dismiss()
        }

        // Handle Cancel button click
        binding.cancelButton.setOnClickListener {
            dismiss()
        }
    }

    private fun updateItemsList() {
        if (favorite.items.isEmpty()) {
            binding.itemsListText.visibility = View.GONE
            binding.noItemsText.visibility = View.VISIBLE
        } else {
            binding.itemsListText.visibility = View.VISIBLE
            binding.noItemsText.visibility = View.GONE
            binding.itemsListText.text = favorite.items.joinToString("\n") { "• $it" }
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