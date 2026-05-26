package com.example.abcbank.presentation.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.abcbank.databinding.DialogStatisticsBinding
import com.example.abcbank.presentation.adapters.StatisticsAdapter
import com.example.abcbank.presentation.main.MainViewModel
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import androidx.fragment.app.activityViewModels

class StatisticsBottomSheetFragment : BottomSheetDialogFragment() {

    private var _binding: DialogStatisticsBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: StatisticsAdapter

    private val viewModel: MainViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DialogStatisticsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupCloseButton()
        observeData()
    }

    private fun setupRecyclerView() {
        adapter = StatisticsAdapter()
        binding.rvStatistics.layoutManager = LinearLayoutManager(requireContext())
        binding.rvStatistics.adapter = adapter
    }

    private fun setupCloseButton() {
        binding.btnClose.setOnClickListener {
            dismiss()
        }
    }

    private fun observeData() {
        viewModel.statistics.observe(viewLifecycleOwner) { allStatistics ->
            val currentPageIndex = viewModel.currentPageIndex.value ?: 0
            val currentPageStatistics = allStatistics.getOrNull(currentPageIndex)
            if (currentPageStatistics != null) {
                adapter.submitList(listOf(currentPageStatistics))
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val TAG = "StatisticsBottomSheet"
    }
}