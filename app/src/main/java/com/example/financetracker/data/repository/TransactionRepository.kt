package com.example.financetracker.data.repository

import com.example.financetracker.data.model.Transaction
import java.time.YearMonth
import java.util.*

class TransactionRepository {
    // TODO: Replace with actual database implementation
    private val transactions = mutableListOf<Transaction>()

    suspend fun getTransactionsForMonth(month: YearMonth): List<Transaction> {
        return transactions.filter { transaction ->
            val calendar = Calendar.getInstance().apply { time = transaction.date }
            val transactionMonth = calendar.get(Calendar.MONTH)
            val transactionYear = calendar.get(Calendar.YEAR)
            
            transactionMonth == month.monthValue - 1 && transactionYear == month.year
        }
    }

    suspend fun addTransaction(transaction: Transaction) {
        transactions.add(transaction)
    }

    suspend fun updateTransaction(transaction: Transaction) {
        val index = transactions.indexOfFirst { it.id == transaction.id }
        if (index != -1) {
            transactions[index] = transaction
        }
    }

    suspend fun deleteTransaction(transactionId: String) {
        transactions.removeIf { it.id == transactionId }
    }

    suspend fun getTransactionById(transactionId: String): Transaction? {
        return transactions.find { it.id == transactionId }
    }
} 