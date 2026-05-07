package com.example.abcbank.domain.models

data class PageStatistics(
    val pageNumber: Int,
    val itemCount: Int,
    val topCharacters: List<CharacterOccurrence>
)

data class CharacterOccurrence(
    val character: Char,
    val count: Int
)
