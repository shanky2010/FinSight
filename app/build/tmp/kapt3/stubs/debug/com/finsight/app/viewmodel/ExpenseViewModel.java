package com.finsight.app.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0019J$\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\u0006\u0010.\u001a\u00020\nH\u0002J\u000e\u0010/\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0019J\u001a\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002010\u00070\u00122\u0006\u00102\u001a\u000203J\u0006\u00104\u001a\u00020*J\u0016\u00105\u001a\u00020*2\u0006\u00106\u001a\u00020\u00162\u0006\u00107\u001a\u00020\u0016J\u000e\u00108\u001a\u00020*2\u0006\u00109\u001a\u000201J\u000e\u0010:\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0019R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00070\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u001d\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00070\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u000e\u0010!\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00070\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0014R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0014R\u0017\u0010\'\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0014\u00a8\u0006;"}, d2 = {"Lcom/finsight/app/viewmodel/ExpenseViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "_categorySummaries", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/finsight/app/data/model/CategorySummary;", "_monthlyTotal", "", "_prevMonthTotal", "_reportCategoryTotals", "Lcom/finsight/app/data/db/CategoryTotal;", "_reportTotal", "_savingStatus", "", "categorySummaries", "Landroidx/lifecycle/LiveData;", "getCategorySummaries", "()Landroidx/lifecycle/LiveData;", "monthEnd", "", "monthStart", "monthlyExpenses", "Lcom/finsight/app/data/model/Expense;", "getMonthlyExpenses", "monthlyTotal", "getMonthlyTotal", "prevMonthTotal", "getPrevMonthTotal", "recentExpenses", "getRecentExpenses", "repo", "Lcom/finsight/app/data/repository/ExpenseRepository;", "reportCategoryTotals", "getReportCategoryTotals", "reportTotal", "getReportTotal", "savingStatus", "getSavingStatus", "addExpense", "", "expense", "buildCategorySummaries", "totals", "grandTotal", "deleteExpense", "getBudgetsForMonth", "Lcom/finsight/app/data/model/Budget;", "monthYear", "", "loadMonthlyStats", "loadReportData", "startMillis", "endMillis", "saveBudget", "budget", "updateExpense", "app_debug"})
public final class ExpenseViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.finsight.app.data.repository.ExpenseRepository repo = null;
    private final long monthStart = 0L;
    private final long monthEnd = 0L;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.finsight.app.data.model.Expense>> recentExpenses = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.finsight.app.data.model.Expense>> monthlyExpenses = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Double> _monthlyTotal = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.Double> monthlyTotal = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Double> _prevMonthTotal = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.Double> prevMonthTotal = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.util.List<com.finsight.app.data.model.CategorySummary>> _categorySummaries = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.finsight.app.data.model.CategorySummary>> categorySummaries = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> _savingStatus = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.Boolean> savingStatus = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.util.List<com.finsight.app.data.db.CategoryTotal>> _reportCategoryTotals = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.finsight.app.data.db.CategoryTotal>> reportCategoryTotals = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Double> _reportTotal = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.Double> reportTotal = null;
    
    public ExpenseViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application application) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.finsight.app.data.model.Expense>> getRecentExpenses() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.finsight.app.data.model.Expense>> getMonthlyExpenses() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Double> getMonthlyTotal() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Double> getPrevMonthTotal() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.finsight.app.data.model.CategorySummary>> getCategorySummaries() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Boolean> getSavingStatus() {
        return null;
    }
    
    public final void loadMonthlyStats() {
    }
    
    private final java.util.List<com.finsight.app.data.model.CategorySummary> buildCategorySummaries(java.util.List<com.finsight.app.data.db.CategoryTotal> totals, double grandTotal) {
        return null;
    }
    
    public final void addExpense(@org.jetbrains.annotations.NotNull()
    com.finsight.app.data.model.Expense expense) {
    }
    
    public final void updateExpense(@org.jetbrains.annotations.NotNull()
    com.finsight.app.data.model.Expense expense) {
    }
    
    public final void deleteExpense(@org.jetbrains.annotations.NotNull()
    com.finsight.app.data.model.Expense expense) {
    }
    
    public final void saveBudget(@org.jetbrains.annotations.NotNull()
    com.finsight.app.data.model.Budget budget) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.finsight.app.data.model.Budget>> getBudgetsForMonth(@org.jetbrains.annotations.NotNull()
    java.lang.String monthYear) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.finsight.app.data.db.CategoryTotal>> getReportCategoryTotals() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Double> getReportTotal() {
        return null;
    }
    
    public final void loadReportData(long startMillis, long endMillis) {
    }
}