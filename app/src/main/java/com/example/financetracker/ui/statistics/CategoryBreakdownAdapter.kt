package com.example.financetracker.ui.statistics

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.financetracker.databinding.ItemCategoryBreakdownBinding
import java.text.NumberFormat
import java.util.*

class CategoryBreakdownAdapter : ListAdapter<CategoryBreakdown, CategoryBreakdownAdapter.ViewHolder>(CategoryBreakdownDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCategoryBreakdownBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ViewHolder(private val binding: ItemCategoryBreakdownBinding) : RecyclerView.ViewHolder(binding.root) {
        private val currencyFormatter = NumberFormat.getCurrencyInstance(Locale.US)

        fun bind(breakdown: CategoryBreakdown) {
            binding.apply {
                categoryNameTextView.text = breakdown.categoryName
                amountTextView.text = currencyFormatter.format(breakdown.amount)
                percentageTextView.text = String.format("%.1f%%", breakdown.percentage)
                progressIndicator.progress = breakdown.percentage.toInt()
            }
        }
    }

    private class CategoryBreakdownDiffCallback : DiffUtil.ItemCallback<CategoryBreakdown>() {
        override fun areItemsTheSame(oldItem: CategoryBreakdown, newItem: CategoryBreakdown): Boolean {
            return oldItem.categoryName == newItem.categoryName
        }

        override fun areContentsTheSame(oldItem: CategoryBreakdown, newItem: CategoryBreakdown): Boolean {
            return oldItem == newItem
        }
    }
} 