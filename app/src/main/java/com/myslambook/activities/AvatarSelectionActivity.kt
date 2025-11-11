package com.myslambook.activities

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.myslambook.R
import com.myslambook.databinding.ActivityAvatarSelectionBinding
import com.myslambook.databinding.ItemAvatarBinding

class AvatarSelectionActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAvatarSelectionBinding

    // Add your avatar drawable resources here
    private val avatarList = listOf(
        R.drawable.avatar_1,
        R.drawable.avatar_2,
        R.drawable.avatar_3,
        R.drawable.avatar_4,
        R.drawable.avatar_5,
        R.drawable.avatar_6,
        R.drawable.default_avatar,
        R.drawable.ic_person
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAvatarSelectionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerView()
    }

    private fun setupToolbar() {
        binding.toolbar.title = "Select Avatar"
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun setupRecyclerView() {
        binding.recyclerView.apply {
            layoutManager = GridLayoutManager(this@AvatarSelectionActivity, 3)
            adapter = AvatarAdapter(avatarList) { selectedAvatarId ->
                val resultIntent = Intent().apply {
                    putExtra("selectedAvatar", selectedAvatarId)
                }
                setResult(Activity.RESULT_OK, resultIntent)
                finish()
            }
        }
    }

    private class AvatarAdapter(
        private val avatars: List<Int>,
        private val onAvatarClick: (Int) -> Unit
    ) : RecyclerView.Adapter<AvatarAdapter.AvatarViewHolder>() {

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AvatarViewHolder {
            val binding = ItemAvatarBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
            return AvatarViewHolder(binding)
        }

        override fun onBindViewHolder(holder: AvatarViewHolder, position: Int) {
            holder.bind(avatars[position])
        }

        override fun getItemCount(): Int = avatars.size

        inner class AvatarViewHolder(
            private val binding: ItemAvatarBinding
        ) : RecyclerView.ViewHolder(binding.root) {

            fun bind(avatarId: Int) {
                binding.avatarImageView.setImageResource(avatarId)
                binding.root.setOnClickListener {
                    onAvatarClick(avatarId)
                }
            }
        }
    }
}