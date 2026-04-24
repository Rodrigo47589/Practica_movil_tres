package upch.rrodriguez.practicatres.data.model

data class BookResponse(
    val items: List<BookItem> = emptyList()
)

data class BookItem(
    val id: String,
    val volumeInfo: VolumeInfo
)

data class VolumeInfo(
    val title: String = "Sin título",
    val imageLinks: ImageLinks? = null
)

data class ImageLinks(
    val thumbnail: String? = null
)