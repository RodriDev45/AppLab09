package com.tecsup.applab09.data.repository

import com.tecsup.applab09.data.api.RetrofitClient
import com.tecsup.applab09.data.model.BookResponse

class BookRepository {
    suspend fun searchBooks(query: String): BookResponse {
        return RetrofitClient.instance.searchBooks(query)
    }
}
