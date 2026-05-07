package com.example.abcbank.data.repository

import com.example.abcbank.data.datasource.MockDataSource
import com.example.abcbank.domain.models.Page
import com.example.abcbank.domain.repository.PageRepository

class PageRepositoryImpl(
    private val dataSource: MockDataSource
) : PageRepository {
    override fun getPages(): List<Page> {
        return dataSource.getPages()
    }
}