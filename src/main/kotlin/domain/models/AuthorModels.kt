// kotlin
package com.meesam.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class AuthorDto(
    val id: Long,
    val name: String,
    val email: String,
    val books: List<BookDto> = emptyList()
)

@Serializable
data class AuthorCreateDto(
    val name: String,
    val email: String
)

@Serializable
data class AuthorUpdateDto(
    val name: String? = null,
    val email: String? = null
)

@Serializable
data class BookDto(
    val id: Long,
    val authorId: Long,
    val title: String,
    val publishedYear: Int? = null
)

@Serializable
data class BookCreateDto(
    val title: String,
    val publishedYear: Int? = null
)

@Serializable
data class BookUpdateDto(
    val title: String? = null,
    val publishedYear: Int? = null
)