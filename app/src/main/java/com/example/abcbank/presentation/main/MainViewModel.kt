package com.example.abcbank.presentation.main

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.abcbank.domain.models.ListItem
import com.example.abcbank.domain.models.Page
import com.example.abcbank.domain.models.PageStatistics
import com.example.abcbank.domain.usecase.FilterItemsUseCase
import com.example.abcbank.domain.usecase.GetPagesUseCase
import com.example.abcbank.domain.usecase.GetStatisticsUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainViewModel(
    private val getPagesUseCase: GetPagesUseCase,
    private val getStatisticsUseCase: GetStatisticsUseCase,
    private val filterItemsUseCase: FilterItemsUseCase,
) : ViewModel() {
    private val _pages = MutableLiveData<List<Page>>()
    val pages: LiveData<List<Page>> = _pages

    private val _statistics = MutableLiveData<List<PageStatistics>>()
    val statistics: LiveData<List<PageStatistics>> = _statistics

    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading

    private val _selectedPageIndex = MutableLiveData(0)
    val currentPageIndex: LiveData<Int> = _selectedPageIndex

    private val _searchQuery = MutableStateFlow("")

    private val _filteredItems = MutableLiveData<List<ListItem>>()
    val filteredItems: LiveData<List<ListItem>> = _filteredItems

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    init {
        loadPages()
        setupSearchDebounce()
    }

    fun loadPages() {
        viewModelScope.launch {
            _isLoading.value = true

            try {
                delay(500)
                val loadedPages = withContext(Dispatchers.IO) {
                    getPagesUseCase()
                }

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
        val currentPages = _pages.value ?: return
        val pageIndex = _selectedPageIndex.value ?: 0
        val query = _searchQuery.value

        val currentPage = currentPages.getOrNull(pageIndex) ?: return

        val filtered = filterItemsUseCase(currentPage.items, query)

        _filteredItems.value = filtered
    }
}