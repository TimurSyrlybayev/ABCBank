package com.example.abcbank.domain.usecase

import com.example.abcbank.domain.models.Page
import com.example.abcbank.domain.repository.PageRepository

class GetPagesUseCase(
    private val repository: PageRepository
) {
    operator fun invoke(): List<Page> {
        return repository.getPages()
    }
}
