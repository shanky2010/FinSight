package com.finsight.app.ui.reports

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.LinearLayout
import com.finsight.app.databinding.ViewCategoryRowBinding

class CategoryRowView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : LinearLayout(context, attrs) {

    private val binding = ViewCategoryRowBinding.inflate(
        LayoutInflater.from(context), this, true
    )

    fun setData(icon: String, label: String, amount: String, percent: Int, color: Int) {
        binding.tvIcon.text          = icon
        binding.tvLabel.text         = label
        binding.tvAmount.text        = amount
        binding.tvPercent.text       = "$percent%"
        binding.progressBar.progress = percent.coerceIn(0, 100)
        binding.progressBar.setIndicatorColor(color)
        binding.colorDot.setColorFilter(color)
    }
}
