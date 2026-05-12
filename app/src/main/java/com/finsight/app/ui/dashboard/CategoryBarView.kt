package com.finsight.app.ui.dashboard

import android.content.Context
import android.graphics.Color
import android.util.AttributeSet
import android.widget.LinearLayout
import android.view.LayoutInflater
import com.finsight.app.databinding.ViewCategoryBarBinding

class CategoryBarView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : LinearLayout(context, attrs) {

    private val binding = ViewCategoryBarBinding.inflate(
        LayoutInflater.from(context), this, true
    )

    fun setData(label: String, amount: String, progress: Int, color: Int) {
        binding.tvCategoryLabel.text  = label
        binding.tvCategoryAmount.text = amount
        binding.progressBar.progress  = progress.coerceIn(0, 100)
        binding.progressBar.setIndicatorColor(color)
    }
}
