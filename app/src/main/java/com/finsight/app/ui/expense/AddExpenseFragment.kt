package com.finsight.app.ui.expense

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.finsight.app.data.model.Expense
import com.finsight.app.databinding.FragmentAddExpenseBinding
import com.finsight.app.utils.CategoryUtils
import com.finsight.app.utils.DateUtils
import com.finsight.app.viewmodel.ExpenseViewModel
import com.google.android.material.chip.Chip
import java.util.*

class AddExpenseFragment : Fragment() {

    private var _binding: FragmentAddExpenseBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ExpenseViewModel by activityViewModels()

    private var selectedDate = System.currentTimeMillis()
    private var selectedCategory = "Food"
    private var editExpenseId: Int = -1

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddExpenseBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Check if edit mode
        arguments?.let {
            editExpenseId = it.getInt("expenseId", -1)
        }

        setupCategoryChips()
        setupDatePicker()
        setupSaveButton()
        setupBackButton()

        if (editExpenseId != -1) {
            binding.tvTitle.text = "Edit expense"
            loadExpenseForEdit()
        }
    }

    private fun setupCategoryChips() {
        CategoryUtils.CATEGORIES.forEach { category ->
            val chip = Chip(requireContext()).apply {
                text = category
                isCheckable = true
                isChecked = (category == selectedCategory)
                setOnCheckedChangeListener { _, checked ->
                    if (checked) selectedCategory = category
                }
            }
            binding.chipGroupCategory.addView(chip)
        }
    }

    private fun setupDatePicker() {
        updateDateLabel()
        binding.btnPickDate.setOnClickListener {
            val cal = Calendar.getInstance().apply { timeInMillis = selectedDate }
            DatePickerDialog(
                requireContext(),
                { _, year, month, day ->
                    val newCal = Calendar.getInstance()
                    newCal.set(year, month, day)
                    selectedDate = newCal.timeInMillis
                    updateDateLabel()
                },
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            ).show()
        }
    }

    private fun updateDateLabel() {
        binding.tvSelectedDate.text = DateUtils.formatDate(selectedDate)
    }

    private fun setupSaveButton() {
        binding.btnSave.setOnClickListener {
            val amountStr = binding.etAmount.text.toString().trim()
            if (amountStr.isBlank()) {
                binding.tilAmount.error = "Enter an amount"
                return@setOnClickListener
            }
            val amount = amountStr.toDoubleOrNull()
            if (amount == null || amount <= 0) {
                binding.tilAmount.error = "Enter a valid amount"
                return@setOnClickListener
            }
            binding.tilAmount.error = null

            val note = binding.etNote.text.toString().trim()
            val expense = Expense(
                id       = if (editExpenseId != -1) editExpenseId else 0,
                amount   = amount,
                category = selectedCategory,
                note     = note,
                date     = selectedDate
            )

            if (editExpenseId != -1) {
                viewModel.updateExpense(expense)
                Toast.makeText(requireContext(), "Expense updated", Toast.LENGTH_SHORT).show()
            } else {
                viewModel.addExpense(expense)
                Toast.makeText(requireContext(), "Expense saved", Toast.LENGTH_SHORT).show()
            }
            findNavController().navigateUp()
        }
    }

    private fun setupBackButton() {
        binding.btnBack.setOnClickListener { findNavController().navigateUp() }
    }

    private fun loadExpenseForEdit() {
        viewModel.monthlyExpenses.observe(viewLifecycleOwner) { expenses ->
            expenses.find { it.id == editExpenseId }?.let { expense ->
                binding.etAmount.setText(expense.amount.toString())
                binding.etNote.setText(expense.note)
                selectedDate = expense.date
                selectedCategory = expense.category
                updateDateLabel()
                // Check correct chip
                for (i in 0 until binding.chipGroupCategory.childCount) {
                    val chip = binding.chipGroupCategory.getChildAt(i) as? Chip
                    chip?.isChecked = chip?.text == selectedCategory
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
