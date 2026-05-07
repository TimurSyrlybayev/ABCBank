package com.example.abcbank.domain.usecase

import com.example.abcbank.domain.models.CharacterOccurrence
import com.example.abcbank.domain.models.Page
import com.example.abcbank.domain.models.PageStatistics

class GetStatisticsUseCase {
    operator fun invoke(pages: List<Page>): List<PageStatistics> {
        return pages.mapIndexed { index, page ->
            PageStatistics(
                pageNumber = index + 1,
                itemCount = page.items.size,
                topCharacters = calculateTopCharacters(page)
            )
        }
    }

    private fun calculateTopCharacters(page: Page): List<CharacterOccurrence> {
        val allText = page.items.joinToString("") {
            "${it.title}${it.subtitle}"
        }.lowercase()

        val charCounts = allText
            .filter { it.isLetter() }
            .groupingBy { it }
            .eachCount()

        return charCounts
            .entries
            .sortedByDescending { it.value }
            .take(3)
            .map { CharacterOccurrence(it.key, it.value) }
    }
}