package com.example.abcbank.domain

import com.example.abcbank.domain.models.ListItem
import com.example.abcbank.domain.models.Page
import com.example.abcbank.domain.usecase.GetStatisticsUseCase
import org.junit.Assert.assertEquals
import org.junit.Test

class GetStatisticsUseCaseTest {

    private val useCase = GetStatisticsUseCase()

    @Test
    fun `calculates correct item count`() {
        val page = Page(
            imageRes = 0,
            items = listOf(
                ListItem("Apple", "A fruit", 0),
                ListItem("Banana", "Yellow fruit", 0)
            )
        )

        val result = useCase(listOf(page))

        assertEquals(2, result[0].itemCount)
    }

    @Test
    fun `calculates top characters correctly`() {
        val page = Page(
            imageRes = 0,
            items = listOf(
                ListItem("aa", "", 0),
                ListItem("a", "", 0)
            )
        )

        val result = useCase(listOf(page))

        val top = result[0].topCharacters.first()

        assertEquals('a', top.character)
        assertEquals(3, top.count)
    }

}