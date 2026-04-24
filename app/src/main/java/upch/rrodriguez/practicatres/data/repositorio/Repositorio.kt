package upch.rrodriguez.practicatres.data.repositorio

import upch.rrodriguez.practicatres.data.model.BookItem
import upch.rrodriguez.practicatres.data.remote.RetrofitInstance

class Repositorio {

    suspend fun getBooks(): List<BookItem> {
        return try {
            val response = RetrofitInstance.api.getBooks()
            response.items
        } catch (e: Exception) {
            emptyList()
        }
    }
}