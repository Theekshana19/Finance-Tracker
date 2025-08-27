package com.example.financetracker.ui.statistics

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.financetracker.R
import com.example.financetracker.databinding.FragmentStatisticsBinding
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.formatter.PercentFormatter

class StatisticsFragment : Fragment() {

    private var _binding: FragmentStatisticsBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: StatisticsViewModel
    private lateinit var categoryBreakdownAdapter: CategoryBreakdownAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStatisticsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[StatisticsViewModel::class.java]
        setupRecyclerView()
        setupCharts()
        observeData()
    }

    private fun setupRecyclerView() {
        categoryBreakdownAdapter = CategoryBreakdownAdapter()
        binding.categoryBreakdownRecyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = categoryBreakdownAdapter
        }
    }

    private fun setupCharts() {
        setupPieChart()
        setupLineChart()
    }

    private fun setupPieChart() {
        binding.pieChart.apply {
            description.isEnabled = false
            setUsePercentValues(true)
            legend.isEnabled = true
            setEntryLabelColor(Color.WHITE)
            setEntryLabelTextSize(12f)
            setHoleRadius(58f)
            setTransparentCircleRadius(61f)
        }
    }

    private fun setupLineChart() {
        binding.lineChart.apply {
            description.isEnabled = false
            legend.isEnabled = true
            setTouchEnabled(true)
            setDrawGridBackground(false)
            setDrawBorders(false)
            axisLeft.setDrawGridLines(true)
            axisRight.isEnabled = false
            xAxis.setDrawGridLines(false)
        }
    }

    private fun observeData() {
        viewModel.categoryBreakdown.observe(viewLifecycleOwner) { breakdown ->
            updatePieChart(breakdown)
            categoryBreakdownAdapter.submitList(breakdown)
        }

        viewModel.spendingTrends.observe(viewLifecycleOwner) { trends ->
            updateLineChart(trends)
        }
    }

    private fun updatePieChart(breakdown: List<CategoryBreakdown>) {
        val entries = breakdown.map { 
            PieEntry(it.amount.toFloat(), it.categoryName)
        }

        val dataSet = PieDataSet(entries, "Expenses by Category").apply {
            colors = getChartColors()
            valueTextSize = 14f
            valueFormatter = PercentFormatter(binding.pieChart)
        }

        binding.pieChart.data = PieData(dataSet)
        binding.pieChart.invalidate()
    }

    private fun updateLineChart(trends: List<SpendingTrend>) {
        val entries = trends.mapIndexed { index, trend ->
            Entry(index.toFloat(), trend.amount.toFloat())
        }

        val dataSet = LineDataSet(entries, "Monthly Spending").apply {
            color = resources.getColor(R.color.primary, null)
            lineWidth = 2f
            circleRadius = 4f
            circleColors = listOf(resources.getColor(R.color.primary, null))
            valueTextSize = 12f
        }

        binding.lineChart.data = LineData(dataSet)
        binding.lineChart.invalidate()
    }

    private fun getChartColors(): List<Int> {
        return listOf(
            Color.parseColor("#FF6B6B"),
            Color.parseColor("#4ECDC4"),
            Color.parseColor("#45B7D1"),
            Color.parseColor("#96CEB4"),
            Color.parseColor("#FFEEAD"),
            Color.parseColor("#D4A5A5"),
            Color.parseColor("#9B59B6"),
            Color.parseColor("#3498DB")
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
} 