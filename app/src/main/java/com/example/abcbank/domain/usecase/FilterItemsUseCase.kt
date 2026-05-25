package com.example.abcbank.domain.usecase

import com.example.abcbank.domain.models.ListItem

class FilterItemsUseCase {
    operator fun invoke(items: List<ListItem>, query: String): List<ListItem> {
        if (query.isEmpty()) return items

        return items.filter { item ->
            item.title.contains(query, ignoreCase = true) ||
                    item.subtitle.contains(query, ignoreCase = true)
        }
    }
}