package com.example.utsptb.data.repositories

import com.android.identity.util.UUID
import com.example.utsptb.R
import com.example.utsptb.data.models.Book
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

object BookRepository {
    private val _books = MutableStateFlow<List<Book>>(
        listOf(
            Book(UUID.randomUUID().toString(), "Laskar Pelangi", "Andrea Hirata", "Kisah inspiratif anak Belitong.", R.drawable.laskar_pelangi),
            Book(UUID.randomUUID().toString(), "Bumi Manusia", "Pramoedya A. Toer", "Kisah perjuangan Minke di masa kolonial.", R.drawable.bumi_manusia),
            Book(UUID.randomUUID().toString(), "Negeri 5 Menara", "Ahmad Fuadi", "Cerita motivasi di pesantren.", R.drawable.negeri_5_menara)
        )
    )

    val books: StateFlow<List<Book>> = _books

    fun addBook(title: String, author: String, description: String) {
        val newBook = Book(
            id = UUID.randomUUID().toString(),
            title = title,
            author = author,
            description = description,
            imageRes = R.drawable.ic_launcher_background
        )

        val currentList = _books.value.toMutableList()
        currentList.add(0, newBook)
        _books.value = currentList
    }

    fun toggleFavoriteStatus(bookId: String) {
        val currentBooks = _books.value
        _books.value = currentBooks.map { book ->
            if (book.id == bookId) {
                Book(
                    id = book.id,
                    title = book.title,
                    author = book.author,
                    description = book.description,
                    imageRes = book.imageRes,
                    isFavorite = !book.isFavorite
                )
            } else {
                book
            }
        }
    }
}