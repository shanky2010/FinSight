package com.finsight.app.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.finsight.app.data.db.AppDatabase
import com.finsight.app.data.db.CategoryTotal
import com.finsight.app.data.model.Budget
import com.finsight.app.data.model.CategorySummary
import com.finsight.app.data.model.Expense
import com.finsight.app.data.repository.ExpenseRepository
import com.finsight.app.utils.DateUtils
import kotlinx.coroutines.launch

class ExpenseViewModel(application: Application) : AndroidViewModel(application) {

    private val repo = ExpenseRepository(AppDatabase.getInstance(application))

    // ── Current month bounds ──────────────────────────────────
    private val monthStart = DateUtils.getMonthStartMillis()
    private val monthEnd   = DateUtils.getMonthEndMillis()

    // ── LiveData exposed to UI ────────────────────────────────
    val recentExpenses = repo.getRecentExpenses()
    val monthlyExpenses = repo.getExpensesByMonth(monthStart, monthEnd)

    private val _monthlyTotal = MutableLiveData<Double>()
    val monthlyTotal: LiveData<Double> = _monthlyTotal

    private val _prevMonthTotal = MutableLiveData<Double>()
    val prevMonthTotal: LiveData<Double> = _prevMonthTotal

    private val _categorySummaries = MutableLiveData<List<CategorySummary>>()
    val categorySummaries: LiveData<List<CategorySummary>> = _categorySummaries

    private val _savingStatus = MutableLiveData<Boolean>()
    val savingStatus: LiveData<Boolean> = _savingStatus

    init {
        loadMonthlyStats()
    }

    fun loadMonthlyStats() {
        viewModelScope.launch {
            val total = repo.getTotalByMonth(monthStart, monthEnd)
            _monthlyTotal.value = total

            val (prevStart, prevEnd) = DateUtils.getPreviousMonthMillis()
            val prevTotal = repo.getTotalByMonth(prevStart, prevEnd)
            _prevMonthTotal.value = prevTotal

            val categoryTotals = repo.getCategoryTotals(monthStart, monthEnd)
            val summaries = buildCategorySummaries(categoryTotals, total)
            _categorySummaries.value = summaries
        }
    }

    private fun buildCategorySummaries(
        totals: List<CategoryTotal>,
        grandTotal: Double
    ): List<CategorySummary> {
        return totals.map { ct ->
            val pct = if (grandTotal > 0) (ct.total / grandTotal * 100).toFloat() else 0f
            CategorySummary(ct.category, ct.total, pct)
        }
    }

    // ── CRUD ──────────────────────────────────────────────────

    fun addExpense(expense: Expense) {
        viewModelScope.launch {
            _savingStatus.value = false
            repo.insertExpense(expense)
            loadMonthlyStats()
            _savingStatus.value = true
        }
    }

    fun updateExpense(expense: Expense) {
        viewModelScope.launch {
            repo.updateExpense(expense)
            loadMonthlyStats()
        }
    }

    fun deleteExpense(expense: Expense) {
        viewModelScope.launch {
            repo.deleteExpense(expense)
            loadMonthlyStats()
        }
    }

    // ── Budget ────────────────────────────────────────────────

    fun saveBudget(budget: Budget) {
        viewModelScope.launch { repo.insertBudget(budget) }
    }

    fun getBudgetsForMonth(monthYear: String) =
        repo.getBudgetsByMonth(monthYear)

    // ── Reports: category totals for custom range ─────────────

    private val _reportCategoryTotals = MutableLiveData<List<CategoryTotal>>()
    val reportCategoryTotals: LiveData<List<CategoryTotal>> = _reportCategoryTotals

    private val _reportTotal = MutableLiveData<Double>()
    val reportTotal: LiveData<Double> = _reportTotal

    fun loadReportData(startMillis: Long, endMillis: Long) {
        viewModelScope.launch {
            val totals = repo.getCategoryTotals(startMillis, endMillis)
            _reportCategoryTotals.value = totals
            _reportTotal.value = repo.getTotalByMonth(startMillis, endMillis)
        }
    }
}
