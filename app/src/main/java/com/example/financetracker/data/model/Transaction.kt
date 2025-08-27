package com.example.financetracker.data.model

import java.util.Date

data class Transaction(
    val id: String,
    val amount: Double,
    val categoryId: String,
    val date: Date,
    val description: String,
    val type: TransactionType
)

enum class TransactionType {
    INCOME,
    EXPENSE
} 