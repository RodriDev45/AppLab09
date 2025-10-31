package com.tecsup.applab09.ui.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tecsup.applab09.data.model.Book
import com.tecsup.applab09.data.repository.BookRepository
import kotlinx.coroutines.launch

class BookViewModel : ViewModel() {

    private val repo = BookRepository()

    val booksLiveData = MutableLiveData<List<Book>>()
    val isLoading = MutableLiveData<Boolean>()
    val errorMessage = MutableLiveData<String>()

    fun searchBooks(query: String) {
        viewModelScope.launch {
            try {
                isLoading.value = true
                val response = repo.searchBooks(query)
                booksLiveData.value = response.books
            } catch (e: Exception) {
                errorMessage.value = e.message
            } finally {
                isLoading.value = false
            }
        }
    }
}
