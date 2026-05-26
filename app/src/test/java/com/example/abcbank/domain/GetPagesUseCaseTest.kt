package com.example.abcbank.domain

import com.example.abcbank.domain.models.ListItem
import com.example.abcbank.domain.models.Page
import com.example.abcbank.domain.repository.PageRepository
import com.example.abcbank.domain.usecase.GetPagesUseCase
import org.junit.Assert.assertEquals
import org.junit.Test

class GetPagesUseCaseTest {

    private class FakePageRepository : PageRepository {

        var wasCalled = false

        override fun getPages(): List<Page> {
            wasCalled = true

            return listOf(
                Page(
                    imageRes = 1,
                    items = listOf(
                        ListItem("Test", "Item", 1)
                    )
                )
            )
        }
    }

    @Test
    fun `returns pages from repository`() {
        val repository = FakePageRepository()
        val useCase = GetPagesUseCase(repository)

        val result = useCase()

        assertEquals(1, result.size)
        assertEquals(1, result[0].imageRes)
    }

    @Test
    fun `calls repository method`() {
        val repository = FakePageRepository()
        val useCase = GetPagesUseCase(repository)

        useCase()

        assertEquals(true, repository.wasCalled)
    }
}
