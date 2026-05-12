package com.finsight.app.ui.budget

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.finsight.app.data.model.Budget
import com.finsight.app.databinding.FragmentBudgetBinding
import com.finsight.app.utils.CategoryUtils
import com.finsight.app.utils.CurrencyUtils
import com.finsight.app.utils.DateUtils
import com.finsight.app.viewmodel.ExpenseViewModel
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class BudgetFragment : Fragment() {

    private var _binding: FragmentBudgetBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ExpenseViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBudgetBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val monthYear = DateUtils.getCurrentMonthYear()
        binding.tvMonthLabel.text = DateUtils.getMonthName()

        val budgetsLive = viewModel.getBudgetsForMonth(monthYear)
        val spendingLive = viewModel.categorySummaries

        budgetsLive.observe(viewLifecycleOwner) { budgets ->
            binding.budgetContainer.removeAllViews()
            CategoryUtils.CATEGORIES.forEach { category ->
                val budget = budgets.find { it.category == category }
                val spent  = spendingLive.value?.find { it.category == category }?.total ?: 0.0
                val row    = BudgetRowView(requireContext()).apply {
                    setData(
                        category  = category,
                        limit     = budget?.limitAmount ?: 0.0,
                        spent     = spent,
                        icon      = CategoryUtils.getIcon(category),
                        color     = CategoryUtils.getColor(category)
                    )
                    setOnEditClick { showSetBudgetDialog(category, budget?.limitAmount ?: 0.0, monthYear) }
                }
                binding.budgetContainer.addView(row)
            }
        }
    }

    private fun showSetBudgetDialog(category: String, currentLimit: Double, monthYear: String) {
        val dialogView = LayoutInflater.from(requireContext())
            .inflate(android.R.layout.simple_list_item_1, null)
        val layout = TextInputLayout(requireContext()).apply {
            hint = "Budget limit for $category (₹)"
            setPadding(48, 16, 48, 0)
        }
        val input = TextInputEditText(requireContext()).apply {
            setText(if (currentLimit > 0) currentLimit.toInt().toString() else "")
            inputType = android.text.InputType.TYPE_CLASS_NUMBER
        }
        layout.addView(input)

        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Set budget — $category")
            .setView(layout)
            .setPositiveButton("Save") { _, _ ->
                val amount = input.text.toString().toDoubleOrNull()
                if (amount != null && amount > 0) {
                    viewModel.saveBudget(
                        Budget(category = category, limitAmount = amount, monthYear = monthYear)
                    )
                    Toast.makeText(requireContext(),
                        "Budget set: ${CurrencyUtils.format(amount)}", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
