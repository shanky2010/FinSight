package com.finsight.app.ui.budget

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.LinearLayout
import com.finsight.app.databinding.ViewBudgetRowBinding
import com.finsight.app.utils.CurrencyUtils

class BudgetRowView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : LinearLayout(context, attrs) {

    private val binding = ViewBudgetRowBinding.inflate(
        LayoutInflater.from(context), this, true
    )

    private var onEditClick: (() -> Unit)? = null

    fun setData(
        category: String, limit: Double, spent: Double, icon: String, color: Int
    ) {
        binding.tvIcon.text  = icon
        binding.tvCategory.text = category

        if (limit > 0) {
            val pct = (spent / limit * 100).toInt().coerceIn(0, 100)
            binding.tvStatus.text  = "${CurrencyUtils.format(spent)} / ${CurrencyUtils.format(limit)}"
            binding.progressBar.progress = pct
            binding.progressBar.setIndicatorColor(
                if (pct >= 90) 0xFFE24B4A.toInt() else if (pct >= 70) 0xFFBA7517.toInt() else color
            )
        } else {
            binding.tvStatus.text = "No budget set"
            binding.progressBar.progress = 0
            binding.progressBar.setIndicatorColor(color)
        }

        binding.btnEdit.setOnClickListener { onEditClick?.invoke() }
    }

    fun setOnEditClick(action: () -> Unit) {
        onEditClick = action
    }
}
