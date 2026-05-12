package com.finsight.app.ui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.finsight.app.databinding.FragmentProfileBinding
import com.finsight.app.ui.auth.LoginActivity
import com.finsight.app.viewmodel.AuthViewModel
import com.finsight.app.viewmodel.ExpenseViewModel
import com.finsight.app.utils.CurrencyUtils

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private val authViewModel: AuthViewModel by activityViewModels()
    private val expenseViewModel: ExpenseViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val name = authViewModel.currentUserName
        binding.tvName.text  = name
        binding.tvEmail.text = "Local account"
        binding.tvInitials.text = name.firstOrNull()?.uppercase() ?: "U"

        expenseViewModel.monthlyTotal.observe(viewLifecycleOwner) { total ->
            binding.tvMonthlySpend.text = CurrencyUtils.format(total)
        }
        expenseViewModel.monthlyExpenses.observe(viewLifecycleOwner) { expenses ->
            binding.tvTotalTransactions.text = "${expenses.size} transactions"
        }

        binding.btnSignOut.setOnClickListener {
            authViewModel.signOut(requireContext())
            startActivity(
                Intent(requireContext(), LoginActivity::class.java)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}