package com.finsight.app.data.repository

import androidx.lifecycle.LiveData
import com.finsight.app.data.db.AppDatabase
import com.finsight.app.data.db.CategoryTotal
import com.finsight.app.data.model.Budget
import com.finsight.app.data.model.Expense

class ExpenseRepository(private val db: AppDatabase) {

    private val dao = db.expenseDao()

    suspend fun insertExpense(expense: Expense): Long = dao.insertExpense(expense)

    suspend fun updateExpense(expense: Expense) = dao.updateExpense(expense)

    suspend fun deleteExpense(expense: Expense) = dao.deleteExpense(expense)

    fun getAllExpenses(): LiveData<List<Expense>> = dao.getAllExpenses()

    fun getRecentExpenses(): LiveData<List<Expense>> = dao.getRecentExpenses()

    fun getExpensesByMonth(startMillis: Long, endMillis: Long): LiveData<List<Expense>> =
        dao.getExpensesByMonth(startMillis, endMillis)

    suspend fun getExpensesByMonthSync(startMillis: Long, endMillis: Long): List<Expense> =
        dao.getExpensesByMonthSync(startMillis, endMillis)

    suspend fun getTotalByMonth(startMillis: Long, endMillis: Long): Double =
        dao.getTotalByMonth(startMillis, endMillis) ?: 0.0

    suspend fun getCategoryTotals(startMillis: Long, endMillis: Long): List<CategoryTotal> =
        dao.getCategoryTotals(startMillis, endMillis)

    suspend fun insertBudget(budget: Budget) = dao.insertBudget(budget)

    suspend fun updateBudget(budget: Budget) = dao.updateBudget(budget)

    suspend fun deleteBudget(budget: Budget) = dao.deleteBudget(budget)

    fun getBudgetsByMonth(monthYear: String): LiveData<List<Budget>> =
        dao.getBudgetsByMonth(monthYear)

    suspend fun getBudgetForCategory(category: String, monthYear: String): Budget? =
        dao.getBudgetForCategory(category, monthYear)
}