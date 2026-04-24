package upch.rrodriguez.practicatres.data.remote

import retrofit2.http.GET
import retrofit2.http.Query
import upch.rrodriguez.practicatres.data.model.BookResponse

interface BookApi {

    @GET("volumes")
    suspend fun getBooks(
        @Query("q") query: String = "jazz history"
    ): BookResponse
}