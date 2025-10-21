package com.example.utsptb.data.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.utsptb.data.models.Book
import com.example.utsptb.data.repositories.BookRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class BookViewModel : ViewModel() {
    private val repository = BookRepository
    val books: StateFlow<List<Book>> = BookRepository.books
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun saveBook(title: String, author: String, description: String) {
        viewModelScope.launch {
            repository.addBook(title, author, description)
        }
    }

    fun toggleFavoriteStatus(bookId: String) {
        viewModelScope.launch {
            repository.toggleFavoriteStatus(bookId)
        }
    }
}