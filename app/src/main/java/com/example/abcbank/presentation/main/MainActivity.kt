package com.example.abcbank.presentation.main

import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.coordinatorlayout.widget.CoordinatorLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doOnTextChanged
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.viewpager2.widget.ViewPager2
import com.example.abcbank.R
import com.example.abcbank.data.datasource.MockDataSource
import com.example.abcbank.data.repository.PageRepositoryImpl
import com.example.abcbank.databinding.ActivityMainBinding
import com.example.abcbank.domain.models.Page
import com.example.abcbank.domain.usecase.FilterItemsUseCase
import com.example.abcbank.domain.usecase.GetPagesUseCase
import com.example.abcbank.domain.usecase.GetStatisticsUseCase
import com.example.abcbank.presentation.adapters.ImagePagerAdapter
import com.example.abcbank.presentation.adapters.ListItemsAdapter
import com.example.abcbank.presentation.fragments.StatisticsBottomSheetFragment
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: MainViewModel
    private lateinit var imagePagerAdapter: ImagePagerAdapter
    private lateinit var listItemsAdapter: ListItemsAdapter
    private var pageChangeCallback: ViewPager2.OnPageChangeCallback? = null
    private var searchJob: Job? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupViewModel()
        setupRecyclerView()
        setupSearch()
        setupFAB()
        observeViewModel()
        setupCarousel()
        setupSystemBars()
    }

    private fun setupViewModel() {
        val dataSource = MockDataSource()
        val repository = PageRepositoryImpl(dataSource)
        val getPagesUseCase = GetPagesUseCase(repository)
        val getStatisticsUseCase = GetStatisticsUseCase()
        val filterItemsUseCase = FilterItemsUseCase()
        val factory = MainViewModelFactory(getPagesUseCase, getStatisticsUseCase, filterItemsUseCase)

        viewModel = ViewModelProvider(this, factory)[MainViewModel::class.java]
    }

    private fun setupRecyclerView() {
        listItemsAdapter = ListItemsAdapter()
        binding.rvRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = listItemsAdapter
        }
    }

    private fun setupCarousel() {
        imagePagerAdapter = ImagePagerAdapter()
        binding.vpCarousel.adapter = imagePagerAdapter

        pageChangeCallback = object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                updatePageIndicator(position)
                viewModel.onPageSelected(position)
            }
        }

        binding.vpCarousel.registerOnPageChangeCallback(pageChangeCallback!!)
    }

    private fun observeViewModel() {
        viewModel.pages.observe(this) { pages ->
            if (pages.isNotEmpty()) {
                imagePagerAdapter.submitList(pages)
                setupPageIndicator(pages.size)
            }
        }

        viewModel.filteredItems.observe(this) { items ->
            listItemsAdapter.submitList(items)
        }

        viewModel.error.observe(this) { message ->
            message?.let {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupSearch() {
        binding.tietSearchField.doOnTextChanged { text, _, _, _ ->
            searchJob?.cancel()

            searchJob = lifecycleScope.launch {
                delay(300)
                viewModel.onSearchQueryChanged(text?.toString().orEmpty())
            }
        }
    }

    private fun setupFAB() {
        binding.fabStatistics.setOnClickListener {
            showStatisticsDialog()
        }
    }

    private fun showStatisticsDialog() {
        val sheet = StatisticsBottomSheetFragment()
        sheet.show(supportFragmentManager, StatisticsBottomSheetFragment.TAG)
    }

    private fun setupPageIndicator(pageCount: Int) {
        binding.llPageIndicator.removeAllViews()

        repeat(pageCount) { index ->
            val dot = ImageView(this).apply {
                setImageResource(
                    if (index == 0) R.drawable.dot_active
                    else R.drawable.dot_inactive
                )
                val margin = resources.getDimensionPixelSize(R.dimen.indicator_margin)
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    setMargins(margin, 0, margin, 0)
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

    private fun setupSystemBars() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            val fabParams = binding.fabStatistics.layoutParams as CoordinatorLayout.LayoutParams
            val margin = resources.getDimensionPixelSize(R.dimen.fab_margin)
            fabParams.bottomMargin = margin + systemBars.bottom
            binding.fabStatistics.layoutParams = fabParams

            insets
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        pageChangeCallback?.let { binding.vpCarousel.unregisterOnPageChangeCallback(it) }
        pageChangeCallback = null
        searchJob?.cancel()
    }
}