package com.example.abcbank.data

import com.example.abcbank.data.datasource.MockDataSource
import com.example.abcbank.data.repository.PageRepositoryImpl
import org.junit.Assert.assertTrue
import org.junit.Test

class PageRepositoryImplTest {
    @Test
    fun `returns data from datasource`() {
        val dataSource = MockDataSource()
        val repository = PageRepositoryImpl(dataSource)

        val result = repository.getPages()

        assertTrue(result.isNotEmpty())
    }
}