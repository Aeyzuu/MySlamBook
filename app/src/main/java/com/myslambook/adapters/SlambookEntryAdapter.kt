package com.myslambook.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.myslambook.data.SlambookEntry
import com.myslambook.databinding.ItemEntryBinding

class SlambookEntryAdapter(
    private val onEntryClick: (SlambookEntry) -> Unit
) : ListAdapter<SlambookEntry, SlambookEntryAdapter.EntryViewHolder>(EntryDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EntryViewHolder {
        val binding = ItemEntryBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return EntryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EntryViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class EntryViewHolder(
        private val binding: ItemEntryBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onEntryClick(getItem(position))
                }
            }
        }

        fun bind(entry: SlambookEntry) {
            binding.apply {
                // Set avatar
                ivAvatar.setImageResource(entry.avatarId)

                // Set name
                tvName.text = "${entry.firstName} ${entry.lastName}"

                // Set nickname
                tvNickname.text = "\"${entry.nickname}\""

                // Set age chip
                if (entry.age != null && entry.age!! > 0) {
                    chipAge.text = "${entry.age} yrs"
                    chipAge.visibility = View.VISIBLE
                } else {
                    chipAge.visibility = View.GONE
                }

                // Set gender chip
                if (!entry.gender.isNullOrEmpty()) {
                    chipGender.text = entry.gender
                    chipGender.visibility = View.VISIBLE
                } else {
                    chipGender.visibility = View.GONE
                }
            }
        }
    }

    private class EntryDiffCallback : DiffUtil.ItemCallback<SlambookEntry>() {
        override fun areItemsTheSame(oldItem: SlambookEntry, newItem: SlambookEntry): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: SlambookEntry, newItem: SlambookEntry): Boolean {
            return oldItem == newItem
        }
    }
}