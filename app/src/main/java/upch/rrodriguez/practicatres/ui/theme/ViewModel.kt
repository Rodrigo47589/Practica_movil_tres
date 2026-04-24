package upch.rrodriguez.practicatres.ui.theme

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import upch.rrodriguez.practicatres.data.model.BookItem
import upch.rrodriguez.practicatres.data.repositorio.Repositorio

class ViewModel : ViewModel() {

    private val repository = Repositorio()

    private val _books = mutableStateOf<List<BookItem>>(emptyList())
    val books: State<List<BookItem>> = _books

    init {
        fetchBooks()
    }

    private fun fetchBooks() {
        viewModelScope.launch {
            _books.value = repository.getBooks()
        }
    }
}