package com.example.abcbank.presentation.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.abcbank.data.datasource.MockDataSource
import com.example.abcbank.data.repository.PageRepositoryImpl
import com.example.abcbank.domain.usecase.FilterItemsUseCase
import com.example.abcbank.domain.usecase.GetPagesUseCase
import com.example.abcbank.domain.usecase.GetStatisticsUseCase
import com.example.abcbank.presentation.theme.ABCBankTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val dataSource = MockDataSource()
        val repository = PageRepositoryImpl(dataSource)
        val getPagesUseCase = GetPagesUseCase(repository)
        val getStatisticsUseCase = GetStatisticsUseCase()
        val filterItemsUseCase = FilterItemsUseCase()
        val factory = MainViewModelFactory(
            getPagesUseCase,
            getStatisticsUseCase,
            filterItemsUseCase
        )

        setContent {
            ABCBankTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScreen(factory = factory)
                }
            }
        }
    }
}