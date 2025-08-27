package com.example.financetracker.model

import java.util.Date

data class Budget(
    val id: String,
    val categoryId: String,
    val amount: Double,
    val period: BudgetPeriod
)

enum class BudgetPeriod {
    DAILY,
    WEEKLY,
    MONTHLY,
    YEARLY
} 