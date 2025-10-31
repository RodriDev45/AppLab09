package com.tecsup.applab09.data.api

import com.tecsup.applab09.data.model.BookResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("1.0/search/{query}")
    suspend fun searchBooks(@Path("query") query: String): BookResponse
}
