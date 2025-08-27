package com.example.financetracker.ui.statistics

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.financetracker.data.model.Transaction
import com.example.financetracker.data.model.TransactionType
import com.example.financetracker.data.repository.TransactionRepository
import kotlinx.coroutines.launch
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.util.Locale

class StatisticsViewModel(
    private val repository: TransactionRepository
) : ViewModel() {

    private val _categoryBreakdown = MutableLiveData<List<CategoryBreakdown>>()
    val categoryBreakdown: LiveData<List<CategoryBreakdown>> = _categoryBreakdown

    private val _spendingTrends = MutableLiveData<List<SpendingTrend>>()
    val spendingTrends: LiveData<List<SpendingTrend>> = _spendingTrends

    init {
        loadStatistics()
    }

    private fun loadStatistics() {
        viewModelScope.launch {
            val currentMonth = YearMonth.now()
            val transactions = repository.getTransactionsForMonth(currentMonth)
            
            updateCategoryBreakdown(transactions)
            updateSpendingTrends(currentMonth)
        }
    }

    private fun updateCategoryBreakdown(transactions: List<Transaction>) {
        val breakdown = transactions
            .filter { it.type == TransactionType.EXPENSE }
            .groupBy { it.categoryId }
            .map { (category, transactions) ->
                CategoryBreakdown(
                    categoryName = category,
                    amount = transactions.sumOf { it.amount }.toLong(),
                    percentage = calculatePercentage(transactions.sumOf { it.amount }.toLong(), transactions)
                )
            }
            .sortedByDescending { it.amount }

        _categoryBreakdown.value = breakdown
    }

    private fun updateSpendingTrends(currentMonth: YearMonth) {
        viewModelScope.launch {
            val last6Months = (0..5).map { currentMonth.minusMonths(it.toLong()) }
            val trends = last6Months.map { month ->
                val transactions = repository.getTransactionsForMonth(month)
                val totalSpending = transactions
                    .filter { it.type == TransactionType.EXPENSE }
                    .sumOf { it.amount }
                
                SpendingTrend(
                    month = month.format(DateTimeFormatter.ofPattern("MMM yyyy", Locale.getDefault())),
                    amount = totalSpending.toLong()
                )
            }.reversed()

            _spendingTrends.value = trends
        }
    }

    private fun calculatePercentage(amount: Long, transactions: List<Transaction>): Float {
        val total = transactions.sumOf { it.amount }.toLong()
        return if (total > 0) (amount.toFloat() / total.toFloat()) * 100 else 0f
    }
}

data class CategoryBreakdown(
    val categoryName: String,
    val amount: Long,
    val percentage: Float
)

data class SpendingTrend(
    val month: String,
    val amount: Long
) 