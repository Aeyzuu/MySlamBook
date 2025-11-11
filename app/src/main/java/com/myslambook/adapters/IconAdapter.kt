package com.myslambook.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.myslambook.databinding.ItemIconBinding

class IconAdapter(
    private val icons: List<Int>, // List of icon resource IDs
    private val onIconSelected: (Int) -> Unit // Callback for icon selection
) : RecyclerView.Adapter<IconAdapter.IconViewHolder>() {

    private var selectedIcon: Int? = null

    inner class IconViewHolder(private val binding: ItemIconBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(iconResId: Int) {
            binding.iconImage.setImageResource(iconResId)

            // Highlight the selected icon with scale and alpha
            val isSelected = selectedIcon == iconResId
            binding.iconImage.alpha = if (isSelected) 1.0f else 0.5f
            binding.iconImage.scaleX = if (isSelected) 1.1f else 1.0f
            binding.iconImage.scaleY = if (isSelected) 1.1f else 1.0f

            // Show selection indicator
            binding.selectionIndicator?.visibility =
                if (isSelected) android.view.View.VISIBLE else android.view.View.GONE

            binding.root.setOnClickListener {
                val previousSelected = selectedIcon
                selectedIcon = iconResId
                onIconSelected(iconResId)

                // Notify only affected items for better performance
                if (previousSelected != null) {
                    notifyItemChanged(icons.indexOf(previousSelected))
                }
                notifyItemChanged(icons.indexOf(iconResId))
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IconViewHolder {
        val binding = ItemIconBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return IconViewHolder(binding)
    }

    override fun onBindViewHolder(holder: IconViewHolder, position: Int) {
        holder.bind(icons[position])
    }

    override fun getItemCount(): Int = icons.size

    fun setSelectedIcon(iconResId: Int) {
        selectedIcon = iconResId
        notifyDataSetChanged()
    }
}