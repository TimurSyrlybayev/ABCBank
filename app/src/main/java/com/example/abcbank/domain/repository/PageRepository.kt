package com.example.abcbank.domain.repository

import com.example.abcbank.domain.models.Page

interface PageRepository {
    fun getPages(): List<Page>
}