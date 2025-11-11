package com.myslambook.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.DialogFragment
import androidx.recyclerview.widget.GridLayoutManager
import com.myslambook.adapters.IconAdapter
import com.myslambook.databinding.FragmentIconSelectionDialogBinding

class IconSelectionDialogFragment : DialogFragment() {

    private var _binding: FragmentIconSelectionDialogBinding? = null
    private val binding get() = _binding!!

    private var icons: List<Int> = emptyList()
    private var currentSelectedIcon: Int? = null
    private var onIconSelected: ((Int) -> Unit)? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentIconSelectionDialogBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupDialog()
        setupRecyclerView()
    }

    private fun setupDialog() {
        dialog?.window?.setBackgroundDrawableResource(android.R.color.transparent)
    }

    private fun setupRecyclerView() {
        binding.iconRecyclerView.layoutManager = GridLayoutManager(context, 4)
        val adapter = IconAdapter(icons) { selectedIcon ->
            onIconSelected?.invoke(selectedIcon)
            dismiss()
        }

        // Set current selected icon if any
        currentSelectedIcon?.let { adapter.setSelectedIcon(it) }

        binding.iconRecyclerView.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val TAG = "IconSelectionDialog"

        fun newInstance(
            icons: List<Int>,
            currentSelectedIcon: Int? = null,
            onIconSelected: (Int) -> Unit
        ): IconSelectionDialogFragment {
            return IconSelectionDialogFragment().apply {
                this.icons = icons
                this.currentSelectedIcon = currentSelectedIcon
                this.onIconSelected = onIconSelected
            }
        }
    }
}