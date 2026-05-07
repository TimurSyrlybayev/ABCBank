package com.example.abcbank.presentation.main

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.abcbank.domain.models.Page
import com.example.abcbank.domain.models.PageStatistics
import com.example.abcbank.domain.usecase.GetPagesUseCase
import com.example.abcbank.domain.usecase.GetStatisticsUseCase

class MainViewModel(
    private val getPagesUseCase: GetPagesUseCase,
    private val getStatisticsUseCase: GetStatisticsUseCase,
) : ViewModel() {
    private val _pages = MutableLiveData<List<Page>>()
    val pages: LiveData<List<Page>> = _pages

    private val _statistics = MutableLiveData<List<PageStatistics>>()
    val statistics: LiveData<List<PageStatistics>> = _statistics

    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading

    init {
        loadPages()
    }

    private fun loadPages() {
            _isLoading.value = true
            try {
                val loadedPages = getPagesUseCase()
                _pages.value = loadedPages
                _statistics.value = getStatisticsUseCase(loadedPages)
            } catch (e: Exception) {
                Log.e("Error", e.toString())
            } finally {
                _isLoading.value = false
            }
    }
}