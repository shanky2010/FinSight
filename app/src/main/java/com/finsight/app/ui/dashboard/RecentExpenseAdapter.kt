package com.finsight.app.ui.dashboard

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.finsight.app.data.model.Expense
import com.finsight.app.databinding.ItemExpenseBinding
import com.finsight.app.utils.CategoryUtils
import com.finsight.app.utils.CurrencyUtils
import com.finsight.app.utils.DateUtils

class RecentExpenseAdapter(
    private val onClick: (Expense) -> Unit
) : ListAdapter<Expense, RecentExpenseAdapter.ViewHolder>(DIFF) {

    inner class ViewHolder(val binding: ItemExpenseBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemExpenseBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val expense = getItem(position)
        with(holder.binding) {
            tvIcon.text        = CategoryUtils.getIcon(expense.category)
            tvCategory.text    = expense.category
            tvNote.text        = expense.note.ifBlank { expense.category }
            tvDate.text        = DateUtils.formatDate(expense.date)
            tvAmount.text      = "-${CurrencyUtils.format(expense.amount)}"
            tvIconBg.setBackgroundColor(
                CategoryUtils.getColor(expense.category).and(0x30FFFFFF.toInt())
            )
            root.setOnClickListener { onClick(expense) }
        }
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<Expense>() {
            override fun areItemsTheSame(a: Expense, b: Expense) = a.id == b.id
            override fun areContentsTheSame(a: Expense, b: Expense) = a == b
        }
    }
}
