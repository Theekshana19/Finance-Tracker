package com.example.financetracker.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.financetracker.databinding.FragmentDashboardBinding
import com.google.android.material.card.MaterialCardView

class DashboardFragment : Fragment() {
    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupClickListeners()
        // TODO: Load actual balance and transactions
    }

    private fun setupClickListeners() {
        binding.addIncomeButton.setOnClickListener {
            // TODO: Show add income dialog
            Toast.makeText(context, "Add Income clicked", Toast.LENGTH_SHORT).show()
        }

        binding.addExpenseButton.setOnClickListener {
            // TODO: Show add expense dialog
            Toast.makeText(context, "Add Expense clicked", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
} 