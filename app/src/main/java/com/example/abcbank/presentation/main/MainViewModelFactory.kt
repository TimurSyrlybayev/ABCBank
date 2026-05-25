package com.example.abcbank.presentation.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.abcbank.domain.usecase.FilterItemsUseCase
import com.example.abcbank.domain.usecase.GetPagesUseCase
import com.example.abcbank.domain.usecase.GetStatisticsUseCase

class MainViewModelFactory(
    private val getPagesUseCase: GetPagesUseCase,
    private val getStatisticsUseCase: GetStatisticsUseCase,
    private val filterItemsUseCase: FilterItemsUseCase
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            return MainViewModel(getPagesUseCase, getStatisticsUseCase, filterItemsUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}