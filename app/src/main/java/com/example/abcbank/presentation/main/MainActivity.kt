package com.example.abcbank.presentation.main

import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.SearchView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.viewpager2.widget.ViewPager2
import com.example.abcbank.R
import com.example.abcbank.data.datasource.MockDataSource
import com.example.abcbank.data.repository.PageRepositoryImpl
import com.example.abcbank.databinding.ActivityMainBinding
import com.example.abcbank.domain.models.Page
import com.example.abcbank.domain.usecase.GetPagesUseCase
import com.example.abcbank.domain.usecase.GetStatisticsUseCase
import com.example.abcbank.presentation.adapters.ImagePagerAdapter
import com.example.abcbank.presentation.adapters.ListItemsAdapter
import com.example.abcbank.presentation.adapters.StatisticsAdapter

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: MainViewModel
    private lateinit var imagePagerAdapter: ImagePagerAdapter
    private lateinit var listItemsAdapter: ListItemsAdapter
    private var searchInitialTop = 0
    private var isSearchSticky = false
    private var currentSearchQuery = ""


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupStickySearch()
        setupViewModel()
        setupRecyclerView()
        setupSearch()
        setupFAB()
        observeViewModel()
    }

    private fun setupViewModel() {
        val dataSource = MockDataSource()
        val repository = PageRepositoryImpl(dataSource)
        val getPagesUseCase = GetPagesUseCase(repository)
        val getStatisticsUseCase = GetStatisticsUseCase()
        val factory = MainViewModelFactory(getPagesUseCase, getStatisticsUseCase)

        viewModel = ViewModelProvider(this, factory)[MainViewModel::class.java]
    }

    private fun setupRecyclerView() {
        binding.rvRecyclerView.layoutManager = LinearLayoutManager(this)
    }

    private fun observeViewModel() {
            viewModel.pages.observe(this) { pages ->
                if (pages.isNotEmpty()) {
                    setupViewPager(pages)
                    setupListAdapter(pages[0])
                }
            }
    }

    private fun setupSearch() {
        binding.svSearchField.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                currentSearchQuery = newText ?: ""
                filterList(currentSearchQuery)
                return true
            }
        })
    }

    private fun setupFAB() {
        binding.fabStatistics.setOnClickListener {
            showStatisticsDialog()
        }
    }

    private fun showStatisticsDialog() {
        val statistics = viewModel.statistics.value ?: return

        val bottomSheet = com.google.android.material.bottomsheet.BottomSheetDialog(this)
        val view = layoutInflater.inflate(R.layout.dialog_statistics, null)

        val recyclerView = view.findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.rv_statistics)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = StatisticsAdapter(statistics)

        val closeButton = view.findViewById<com.google.android.material.button.MaterialButton>(R.id.btn_close)
        closeButton.setOnClickListener {
            bottomSheet.dismiss()
        }

        bottomSheet.setContentView(view)
        bottomSheet.show()
    }

    private fun filterList(query: String) {
        if (!::listItemsAdapter.isInitialized) return

        listItemsAdapter.filter(query)
    }

    private fun setupViewPager(pages: List<Page>) {
        imagePagerAdapter = ImagePagerAdapter(pages)
        binding.vpCarousel.adapter = imagePagerAdapter

        setupPageIndicator(pages.size)

        binding.vpCarousel.registerOnPageChangeCallback(
            object : ViewPager2.OnPageChangeCallback() {
                override fun onPageSelected(position: Int) {
                    updatePageIndicator(position)

                    val currentPage = pages[position]
                    listItemsAdapter.updateItems(
                        currentPage.imageRes,
                        currentPage.items
                    )
                    filterList(currentSearchQuery)
                }
            }
        )
    }

    private fun setupListAdapter(firstPage: Page) {
        listItemsAdapter = ListItemsAdapter(firstPage.imageRes, firstPage.items)
        binding.rvRecyclerView.adapter = listItemsAdapter
    }

    private fun setupPageIndicator(pageCount: Int) {
        binding.llPageIndicator.removeAllViews()

        repeat(pageCount) { index ->
            val dot = ImageView(this).apply {
                setImageResource(
                    if (index == 0) R.drawable.dot_active
                    else R.drawable.dot_inactive
                )
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    setMargins(6, 0, 6, 0)
                }
            }
            binding.llPageIndicator.addView(dot)
        }
    }

    private fun updatePageIndicator(selectedPosition: Int) {
        for (i in 0 until binding.llPageIndicator.childCount) {
            val dot = binding.llPageIndicator.getChildAt(i) as ImageView
            dot.setImageResource(
                if (i == selectedPosition)
                    R.drawable.dot_active
                else
                    R.drawable.dot_inactive
            )
        }
    }

    private fun setupStickySearch() {
        val searchContainer = binding.mcvSearchContainer
        val scrollView = binding.nsvScrollContainer

        searchContainer.viewTreeObserver.addOnGlobalLayoutListener {
            searchInitialTop = searchContainer.top
        }

        scrollView.setOnScrollChangeListener { _, _, scrollY, _, _ ->
            val offset = searchInitialTop - scrollY

            if (offset <= 0) {
                if (!isSearchSticky) {
                    searchContainer.translationY = -offset.toFloat()
                    isSearchSticky = true
                } else {
                    searchContainer.translationY = -offset.toFloat()
                }
            } else {
                searchContainer.translationY = 0f
                isSearchSticky = false
            }
        }
    }
}