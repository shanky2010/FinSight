package com.finsight.app.ui.reports

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.finsight.app.databinding.FragmentReportsBinding
import com.finsight.app.utils.CategoryUtils
import com.finsight.app.utils.CurrencyUtils
import com.finsight.app.utils.DateUtils
import com.finsight.app.viewmodel.ExpenseViewModel
import com.github.mikephil.charting.data.*
import com.github.mikephil.charting.formatter.ValueFormatter

class ReportsFragment : Fragment() {

    private var _binding: FragmentReportsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ExpenseViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentReportsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupCharts()
        observeData()

        binding.tvMonthLabel.text = DateUtils.getMonthName()
    }

    private fun setupCharts() {
        // Pie chart config
        binding.pieChart.apply {
            description.isEnabled = false
            isDrawHoleEnabled = true
            holeRadius = 52f
            transparentCircleRadius = 57f
            setHoleColor(Color.TRANSPARENT)
            legend.isEnabled = true
            setEntryLabelTextSize(12f)
            setEntryLabelColor(Color.DKGRAY)
        }

        // Bar chart config
        binding.barChart.apply {
            description.isEnabled = false
            xAxis.setDrawGridLines(false)
            axisRight.isEnabled = false
            axisLeft.setDrawGridLines(true)
            legend.isEnabled = false
            setFitBars(true)
            animateY(500)
        }
    }

    private fun observeData() {
        val start = DateUtils.getMonthStartMillis()
        val end   = DateUtils.getMonthEndMillis()
        viewModel.loadReportData(start, end)

        viewModel.reportTotal.observe(viewLifecycleOwner) { total ->
            binding.tvTotalAmount.text = CurrencyUtils.format(total)
        }

        viewModel.reportCategoryTotals.observe(viewLifecycleOwner) { totals ->
            if (totals.isEmpty()) return@observe
            updatePieChart(totals.map { it.category to it.total })
            updateBarChart(totals.map { it.category to it.total })
            updateCategoryList(totals.map { it.category to it.total })
        }

        viewModel.prevMonthTotal.observe(viewLifecycleOwner) { prev ->
            binding.tvPrevMonth.text = "Last month: ${CurrencyUtils.format(prev)}"
        }
    }

    private fun updatePieChart(data: List<Pair<String, Double>>) {
        val entries  = data.map { PieEntry(it.second.toFloat(), it.first) }
        val colors   = data.map { CategoryUtils.getColor(it.first) }
        val dataSet  = PieDataSet(entries, "").apply {
            this.colors = colors
            valueTextSize  = 11f
            valueTextColor = Color.WHITE
            sliceSpace = 2f
        }
        dataSet.valueFormatter = object : ValueFormatter() {
            override fun getFormattedValue(value: Float) =
                if (value > 5f) "${"%.0f".format(value)}%" else ""
        }
        binding.pieChart.data = PieData(dataSet)
        binding.pieChart.invalidate()
    }

    private fun updateBarChart(data: List<Pair<String, Double>>) {
        val entries = data.mapIndexed { i, (_, total) ->
            BarEntry(i.toFloat(), total.toFloat())
        }
        val colors = data.map { CategoryUtils.getColor(it.first) }
        val dataSet = BarDataSet(entries, "Spending").apply {
            this.colors = colors
            valueTextSize = 9f
        }
        dataSet.valueFormatter = object : ValueFormatter() {
            override fun getFormattedValue(value: Float) =
                "₹${"%.0f".format(value)}"
        }
        binding.barChart.xAxis.valueFormatter = object : ValueFormatter() {
            override fun getFormattedValue(value: Float) =
                data.getOrNull(value.toInt())?.first?.take(4) ?: ""
        }
        binding.barChart.data = BarData(dataSet)
        binding.barChart.invalidate()
    }

    private fun updateCategoryList(data: List<Pair<String, Double>>) {
        val grandTotal = data.sumOf { it.second }
        binding.categoryListContainer.removeAllViews()
        data.forEach { (category, total) ->
            val pct = if (grandTotal > 0) (total / grandTotal * 100).toInt() else 0
            val row = CategoryRowView(requireContext()).apply {
                setData(
                    icon     = CategoryUtils.getIcon(category),
                    label    = category,
                    amount   = CurrencyUtils.format(total),
                    percent  = pct,
                    color    = CategoryUtils.getColor(category)
                )
            }
            binding.categoryListContainer.addView(row)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
