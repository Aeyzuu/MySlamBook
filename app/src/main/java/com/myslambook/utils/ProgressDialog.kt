package com.myslambook.utils

import android.app.Dialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.Window
import com.myslambook.R
import com.myslambook.databinding.DialogProgressBinding

class ProgressDialog(private val context: Context) {

    private var dialog: Dialog? = null
    private var binding: DialogProgressBinding? = null

    enum class DialogType {
        PROGRESS,
        SUCCESS,
        ERROR
    }

    fun show(type: DialogType = DialogType.PROGRESS, message: String = "Please wait...") {
        dismiss() // Dismiss any existing dialog

        dialog = Dialog(context).apply {
            requestWindowFeature(Window.FEATURE_NO_TITLE)
            binding = DialogProgressBinding.inflate(LayoutInflater.from(context))
            setContentView(binding!!.root)
            setCancelable(false)
            window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

            // Set message
            binding?.tvMessage?.text = message

            // Configure based on type
            when (type) {
                DialogType.PROGRESS -> {
                    binding?.progressBar?.visibility = View.VISIBLE
                    binding?.ivIcon?.visibility = View.GONE
                }
                DialogType.SUCCESS -> {
                    binding?.progressBar?.visibility = View.GONE
                    binding?.ivIcon?.visibility = View.VISIBLE
                    binding?.ivIcon?.setImageResource(R.drawable.ic_check_circle)
                }
                DialogType.ERROR -> {
                    binding?.progressBar?.visibility = View.GONE
                    binding?.ivIcon?.visibility = View.VISIBLE
                    binding?.ivIcon?.setImageResource(R.drawable.ic_error)
                }
            }

            show()
        }
    }

    fun dismiss() {
        dialog?.dismiss()
        dialog = null
        binding = null
    }

    fun isShowing(): Boolean = dialog?.isShowing ?: false
}