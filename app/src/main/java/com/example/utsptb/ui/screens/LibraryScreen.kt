package com.example.utsptb.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.utsptb.data.viewModel.BookViewModel
import com.example.utsptb.ui.components.BookItem
import com.example.utsptb.ui.components.SearchBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibraryScreen(navController: NavController, modifier: Modifier = Modifier, bookViewModel: BookViewModel = viewModel()) {
    val books by bookViewModel.books.collectAsState()
    var query by remember { mutableStateOf("") }
        Column(modifier = modifier) {
            SearchBar(
                query = query,
                onQueryChange = { newQuery -> query = newQuery },
                modifier = Modifier.padding(horizontal = 4.dp, vertical = 16.dp)
            )
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                val filteredBooks = if (query.isEmpty()) {
                    books
                } else {
                    books.filter {
                        it.title.contains(query, ignoreCase = true)
                    }
                }
                items(filteredBooks, key = { book -> book.id }) { book ->
                    BookItem(
                        book = book,
                        onItemClick = { bookId ->
                            navController.navigate("detail/$bookId")
                        }
                    )
                }
            }
        }
    }