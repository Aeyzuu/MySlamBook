package com.myslambook.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.myslambook.data.Slambook
import com.myslambook.databinding.ItemSlambookBinding

class SlambookAdapter(
    private val onSlambookClick: (Slambook) -> Unit
) : ListAdapter<Slambook, SlambookAdapter.SlambookViewHolder>(SlambookDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SlambookViewHolder {
        val binding = ItemSlambookBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return SlambookViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SlambookViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class SlambookViewHolder(
        private val binding: ItemSlambookBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onSlambookClick(getItem(position))
                }
            }
        }

        fun bind(slambook: Slambook) {
            binding.apply {
                tvSlambookName.text = slambook.name
                tvTagline.text = slambook.tagline
                tvCreatedDate.text = "Created: ${slambook.createdDate}"

                val entryCount = slambook.entries.size
                tvEntryCount.text = "$entryCount ${if (entryCount == 1) "entry" else "entries"}"
            }
        }
    }

    private class SlambookDiffCallback : DiffUtil.ItemCallback<Slambook>() {
        override fun areItemsTheSame(oldItem: Slambook, newItem: Slambook): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Slambook, newItem: Slambook): Boolean {
            return oldItem == newItem
        }
    }
}