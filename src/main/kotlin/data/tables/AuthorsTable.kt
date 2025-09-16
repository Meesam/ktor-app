// kotlin
package com.meesam.data.tables

import org.jetbrains.exposed.sql.ReferenceOption
import org.jetbrains.exposed.sql.Table

object AuthorsTable : Table("authors") {
    val id = long("id").autoIncrement()
    val name = varchar("name", 100).index() // index for filtering/sorting
    val email = varchar("email", 255).uniqueIndex()
    override val primaryKey = PrimaryKey(id)
}

object BooksTable : Table("books") {
    val id = long("id").autoIncrement()
    val authorId = long("author_id").references(
        AuthorsTable.id,
        onDelete = ReferenceOption.CASCADE,
        onUpdate = ReferenceOption.CASCADE
    ).index()
    val title = varchar("title", 200)
    val publishedYear = integer("published_year").nullable()
    override val primaryKey = PrimaryKey(id)
}
