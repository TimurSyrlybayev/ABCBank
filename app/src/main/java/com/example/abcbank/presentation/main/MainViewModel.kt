package com.example.abcbank.presentation.main

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.abcbank.domain.models.ListItem
import com.example.abcbank.domain.models.Page
import com.example.abcbank.domain.models.PageStatistics
import com.example.abcbank.domain.usecase.FilterItemsUseCase
import com.example.abcbank.domain.usecase.GetPagesUseCase
import com.example.abcbank.domain.usecase.GetStatisticsUseCase
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.launch

class MainViewModel(
    private val getPagesUseCase: GetPagesUseCase,
    private val getStatisticsUseCase: GetStatisticsUseCase,
    private val filterItemsUseCase: FilterItemsUseCase
) : ViewModel() {
    private val _pages = MutableStateFlow<List<Page>>(emptyList())
    val pages: StateFlow<List<Page>> = _pages.asStateFlow()

    private val _statistics = MutableStateFlow<List<PageStatistics>>(emptyList())
    val statistics: StateFlow<List<PageStatistics>> = _statistics.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _selectedPageIndex = MutableStateFlow(0)
    val currentPageIndex: StateFlow<Int> = _selectedPageIndex.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _filteredItems = MutableStateFlow<List<ListItem>>(emptyList())
    val filteredItems: StateFlow<List<ListItem>> = _filteredItems.asStateFlow()

    init {
        loadPages()
        setupSearchDebounce()
    }

    private fun loadPages() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                delay(1000)
                val loadedPages = getPagesUseCase()
                _pages.value = loadedPages
                _statistics.value = getStatisticsUseCase(loadedPages)
                if (loadedPages.isNotEmpty()) {
                    updateFilteredItems()
                }
            } catch (e: Exception) {
                _error.value = e.toString()
            } finally {
                _isLoading.value = false
            }
        }
    }

    @OptIn(FlowPreview::class)
    private fun setupSearchDebounce() {
        viewModelScope.launch {
            _searchQuery
                .debounce(300)
                .collect {
                    updateFilteredItems()
                }
        }
    }

    fun onPageSelected(pageIndex: Int) {
        _selectedPageIndex.value = pageIndex
        updateFilteredItems()
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    private fun updateFilteredItems() {
        val currentPages = _pages.value
        if (currentPages.isEmpty()) return

        val pageIndex = _selectedPageIndex.value
        val query = _searchQuery.value

        val currentPage = currentPages.getOrNull(pageIndex) ?: return

        val filtered = filterItemsUseCase(currentPage.items, query)

        _filteredItems.value = filtered
    }

    fun clearError() {
        _error.value = null
    }
}