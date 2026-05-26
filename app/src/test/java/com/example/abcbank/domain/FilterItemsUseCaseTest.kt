package com.example.abcbank.domain

import com.example.abcbank.domain.models.ListItem
import com.example.abcbank.domain.usecase.FilterItemsUseCase
import org.junit.Assert.assertEquals
import org.junit.Test

class FilterItemsUseCaseTest {

    private val useCase = FilterItemsUseCase()

    @Test
    fun `returns all items when query is empty`() {
        val items = listOf(
            ListItem("Apple", "Fruit", 0),
            ListItem("Banana", "Yellow fruit", 0)
        )

        val result = useCase(items, "")

        assertEquals(items, result)
    }

    @Test
    fun `filters items by title`() {
        val items = listOf(
            ListItem("Apple", "Fruit", 0),
            ListItem("Banana", "Yellow fruit", 0)
        )

        val result = useCase(items, "app")

        assertEquals(1, result.size)
        assertEquals("Apple", result.first().title)
    }

    @Test
    fun `filters items by subtitle`() {
        val items = listOf(
            ListItem("Apple", "Fruit", 0),
            ListItem("Banana", "Yellow fruit", 0)
        )

        val result = useCase(items, "yellow")

        assertEquals(1, result.size)
        assertEquals("Banana", result.first().title)
    }
}
