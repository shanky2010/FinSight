package com.finsight.app.data.db

import androidx.lifecycle.LiveData
import androidx.room.*
import com.finsight.app.data.model.Budget
import com.finsight.app.data.model.Expense

@Dao
interface ExpenseDao {

    // ── Expense CRUD ──────────────────────────────────────────

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExpense(expense: Expense): Long

    @Update
    suspend fun updateExpense(expense: Expense)

    @Delete
    suspend fun deleteExpense(expense: Expense)

    @Query("SELECT * FROM expenses ORDER BY date DESC")
    fun getAllExpenses(): LiveData<List<Expense>>

    @Query("SELECT * FROM expenses ORDER BY date DESC LIMIT 5")
    fun getRecentExpenses(): LiveData<List<Expense>>

    @Query("SELECT * FROM expenses WHERE date BETWEEN :startMillis AND :endMillis ORDER BY date DESC")
    fun getExpensesByMonth(startMillis: Long, endMillis: Long): LiveData<List<Expense>>

    @Query("SELECT * FROM expenses WHERE date BETWEEN :startMillis AND :endMillis ORDER BY date DESC")
    suspend fun getExpensesByMonthSync(startMillis: Long, endMillis: Long): List<Expense>

    @Query("SELECT SUM(amount) FROM expenses WHERE date BETWEEN :startMillis AND :endMillis")
    suspend fun getTotalByMonth(startMillis: Long, endMillis: Long): Double?

    @Query("SELECT category, SUM(amount) as total FROM expenses WHERE date BETWEEN :startMillis AND :endMillis GROUP BY category ORDER BY total DESC")
    suspend fun getCategoryTotals(startMillis: Long, endMillis: Long): List<CategoryTotal>

    @Query("SELECT * FROM expenses WHERE id = :id")
    suspend fun getExpenseById(id: Int): Expense?

    // ── Budget CRUD ───────────────────────────────────────────

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBudget(budget: Budget)

    @Update
    suspend fun updateBudget(budget: Budget)

    @Delete
    suspend fun deleteBudget(budget: Budget)

    @Query("SELECT * FROM budgets WHERE monthYear = :monthYear")
    fun getBudgetsByMonth(monthYear: String): LiveData<List<Budget>>

    @Query("SELECT * FROM budgets WHERE category = :category AND monthYear = :monthYear LIMIT 1")
    suspend fun getBudgetForCategory(category: String, monthYear: String): Budget?
}

data class CategoryTotal(
    val category: String,
    val total: Double
)
