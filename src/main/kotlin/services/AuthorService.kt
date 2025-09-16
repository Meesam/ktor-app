package com.meesam.services

import com.meesam.data.repositories.AuthRepository
import com.meesam.data.tables.AuthorsTable
import com.meesam.data.tables.BooksTable
import com.meesam.domain.models.AuthorCreateDto
import com.meesam.domain.models.AuthorDto
import com.meesam.domain.models.BookDto
import org.jetbrains.exposed.sql.ResultRow


class ValidationException(message: String) : RuntimeException(message)
class NotFoundException(message: String) : RuntimeException(message)


class AuthorService(
    private val repository: AuthRepository = AuthRepository()
) {

    private fun rowToAuthor(row: ResultRow) = AuthorDto(
        id = row[AuthorsTable.id],
        name = row[AuthorsTable.name],
        email = row[AuthorsTable.email],
        books = emptyList()
    )

    private fun rowToBook(row: ResultRow) = BookDto(
        id = row[BooksTable.id],
        authorId = row[BooksTable.authorId],
        title = row[BooksTable.title],
        publishedYear = row[BooksTable.publishedYear]
    )


    fun validateAuthor(author: AuthorCreateDto){
        if(author.name.isBlank()) throw ValidationException("Name cannot be blank")
        if(author.email.isBlank()) throw ValidationException("Email cannot be blank")
    }

    suspend fun createAuthor(author: AuthorCreateDto): AuthorDto {
        validateAuthor(author)
        return repository.createAuthor(author)
    }

    suspend fun getAllAuthor():List<AuthorDto>{
        return repository.getAllAuthor()
    }
}