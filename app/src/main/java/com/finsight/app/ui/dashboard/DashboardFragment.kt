package com.finsight.app.ui.dashboard

import android.content.SharedPreferences
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.finsight.app.R
import com.finsight.app.databinding.FragmentDashboardBinding
import com.finsight.app.utils.CategoryUtils
import com.finsight.app.utils.CurrencyUtils
import com.finsight.app.utils.DateUtils
import com.finsight.app.viewmodel.ExpenseViewModel

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ExpenseViewModel by activityViewModels()
    private lateinit var recentAdapter: RecentExpenseAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupHeader()
        setupRecyclerView()
        observeData()

        binding.fabAdd.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_addExpense)
        }
    }

    private fun setupHeader() {
        val prefs: SharedPreferences =
            requireContext().getSharedPreferences("finsight_auth", Context.MODE_PRIVATE)
        val name = prefs.getString("user_name", "User") ?: "User"
        binding.tvGreeting.text  = "Hello, $name"
        binding.tvMonthLabel.text = DateUtils.getMonthName()
    }

    private fun setupRecyclerView() {
        recentAdapter = RecentExpenseAdapter { expense ->
            val bundle = android.os.Bundle().apply { putInt("expenseId", expense.id) }
            findNavController().navigate(R.id.action_dashboard_to_editExpense, bundle)
        }
        binding.rvRecentExpenses.apply {
            adapter = recentAdapter
            layoutManager = LinearLayoutManager(requireContext())
            isNestedScrollingEnabled = false
        }
    }

    private fun observeData() {
        viewModel.monthlyTotal.observe(viewLifecycleOwner) { total ->
            binding.tvMonthlyTotal.text = CurrencyUtils.format(total)
        }

        viewModel.prevMonthTotal.observe(viewLifecycleOwner) { _ ->
            val current = viewModel.monthlyTotal.value ?: 0.0
            val prev    = viewModel.prevMonthTotal.value ?: 0.0
            updateComparison(current, prev)
        }

        viewModel.monthlyTotal.observe(viewLifecycleOwner) { current ->
            val prev = viewModel.prevMonthTotal.value ?: 0.0
            updateComparison(current, prev)
        }

        viewModel.categorySummaries.observe(viewLifecycleOwner) { summaries ->
            binding.categoryBreakdown.removeAllViews()
            summaries.take(4).forEach { summary ->
                val bar = CategoryBarView(requireContext()).apply {
                    setData(
                        label    = summary.category,
                        amount   = CurrencyUtils.format(summary.total),
                        progress = summary.percentage.toInt(),
                        color    = CategoryUtils.getColor(summary.category)
                    )
                }
                binding.categoryBreakdown.addView(bar)
            }
        }

        viewModel.recentExpenses.observe(viewLifecycleOwner) { expenses ->
            recentAdapter.submitList(expenses)
            binding.tvNoExpenses.visibility =
                if (expenses.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun updateComparison(current: Double, prev: Double) {
        if (prev > 0) {
            val diff = prev - current
            val pct  = Math.abs(diff / prev * 100).toInt()
            if (diff >= 0) {
                binding.tvComparison.text = "↓ $pct% vs last month"
                binding.tvComparison.setTextColor(
                    resources.getColor(R.color.green_600, null))
            } else {
                binding.tvComparison.text = "↑ $pct% vs last month"
                binding.tvComparison.setTextColor(
                    resources.getColor(R.color.red_600, null))
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
