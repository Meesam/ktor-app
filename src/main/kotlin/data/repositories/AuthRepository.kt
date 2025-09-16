package com.meesam.data.repositories

import com.meesam.data.db.DatabaseFactory.dbQuery
import com.meesam.data.tables.AuthorsTable
import com.meesam.data.tables.BooksTable
import com.meesam.domain.models.*
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq


class AuthRepository {
    suspend fun createAuthor(author: AuthorCreateDto):AuthorDto = dbQuery {
        val insert = AuthorsTable.insert{
            it[name] = author.name
            it[email] = author.email
        }

        val id = insert.resultedValues?.singleOrNull()?.get(AuthorsTable.id)
            ?: error("Failed to retrieve generated id for author")

        AuthorDto(
            id = id,
            name = author.name,
            email = author.email,
            books = emptyList()
        )
    }

    suspend fun getAllAuthor():List<AuthorDto> = dbQuery {
        AuthorsTable.selectAll().map {author->
            AuthorDto(
                id = author[AuthorsTable.id],
                name = author[AuthorsTable.name],
                email = author[AuthorsTable.email],
                books = emptyList()
            )
        }
    }
}