package com.lib.model.repository

import com.lib.model.Book
import com.lib.model.services.BookRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.sql.Connection
import java.time.LocalDateTime
import java.sql.Timestamp

class FakeBookRepository(private val connection: Connection) : BookRepository {

    companion object {
        private const val CREATE_TABLE_BOOK = """
            CREATE TABLE IF NOT EXISTS book (
                id SERIAL PRIMARY KEY,
                title VARCHAR(100) UNIQUE,
                description TEXT,
                author VARCHAR(100),
                publisher VARCHAR(100),
                publication_year INT,
                language VARCHAR(50),
                pages INT,
                genre VARCHAR(50),
                format VARCHAR(50),
                available BOOLEAN,
                created_at TIMESTAMP
            )
        """

        private const val INSERT_BOOK = """
            INSERT INTO book (title, description, author, publisher, publication_year, language, pages, genre, format, available, created_at)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """

        private const val SELECT_ALL_BOOKS = """
            SELECT * FROM book
        """

        private const val SELECT_BOOK_BY_TITLE = """
            SELECT * FROM book WHERE LOWER(title) = LOWER(?)
        """

        private const val DELETE_BOOK_BY_TITLE = """
            DELETE FROM book WHERE LOWER(title) = LOWER(?)
        """

        private const val UPDATE_BOOK_BY_TITLE = """
    UPDATE book SET
        title = ?,
        description = ?,
        author = ?,
        publisher = ?,
        publication_year = ?,
        language = ?,
        pages = ?,
        genre = ?,
        format = ?,
        available = ?,
        created_at = ?
    WHERE LOWER(title) = LOWER(?)
"""

    }

    init {
        val statement = connection.createStatement()
        statement.executeUpdate(CREATE_TABLE_BOOK)
        // Insère des livres par défaut si la table est vide
        val countQuery = connection.prepareStatement("SELECT COUNT(*) FROM book")
        val result = countQuery.executeQuery()
        if (result.next() && result.getInt(1) == 0) {
            val insertStatement = connection.prepareStatement(INSERT_BOOK)

            val sampleBooks = listOf(
                Book(
                    title = "1984",
                    description = "A dystopian social science fiction novel.",
                    author = "George Orwell",
                    publisher = "Secker & Warburg",
                    publicationYear = 1949,
                    language = "English",
                    pages = 328,
                    genre = "Dystopian",
                    format = "Paperback",
                    available = true,
                    createdAt = LocalDateTime.now()
                ),
                Book(
                    title = "Le Petit Prince",
                    description = "A poetic tale of a young prince from a small planet.",
                    author = "Antoine de Saint-Exupéry",
                    publisher = "Gallimard",
                    publicationYear = 1943,
                    language = "French",
                    pages = 96,
                    genre = "Fable",
                    format = "Hardcover",
                    available = true,
                    createdAt = LocalDateTime.now()
                ),
                Book(
                    title = "To Kill a Mockingbird",
                    description = "A novel about racial injustice in the Deep South.",
                    author = "Harper Lee",
                    publisher = "J.B. Lippincott & Co.",
                    publicationYear = 1960,
                    language = "English",
                    pages = 281,
                    genre = "Southern Gothic",
                    format = "Paperback",
                    available = false,
                    createdAt = LocalDateTime.now()
                )
            )

            for (book in sampleBooks) {
                insertStatement.setString(1, book.title)
                insertStatement.setString(2, book.description)
                insertStatement.setString(3, book.author)
                insertStatement.setString(4, book.publisher)
                insertStatement.setInt(5, book.publicationYear)
                insertStatement.setString(6, book.language)
                insertStatement.setInt(7, book.pages)
                insertStatement.setString(8, book.genre)
                insertStatement.setString(9, book.format)
                insertStatement.setBoolean(10, book.available)
                insertStatement.setTimestamp(11, Timestamp.valueOf(book.createdAt))
                insertStatement.addBatch()
            }

            insertStatement.executeBatch()
        }
    }

    override suspend fun allBooks(): List<Book> = withContext(Dispatchers.IO) {
        val books = mutableListOf<Book>()
        val statement = connection.prepareStatement(SELECT_ALL_BOOKS)
        val resultSet = statement.executeQuery()

        while (resultSet.next()) {books.add(toBook(resultSet))}

        return@withContext books
    }

    override suspend fun findBookByName(name: String): Book? = withContext(Dispatchers.IO) {
        val statement = connection.prepareStatement(SELECT_BOOK_BY_TITLE)
        statement.setString(1, name)
        val resultSet = statement.executeQuery()
        return@withContext if (resultSet.next()) toBook(resultSet) else null
    }

    override suspend fun addBook(book: Book): Unit = withContext(Dispatchers.IO) {
        if (findBookByName(book.title) != null) {
            throw IllegalStateException("Cannot duplicate book titles!")
        }

        val statement = connection.prepareStatement(INSERT_BOOK)
        statement.setString(1, book.title)
        statement.setString(2, book.description)
        statement.setString(3, book.author)
        statement.setString(4, book.publisher)
        statement.setInt(5, book.publicationYear)
        statement.setString(6, book.language)
        statement.setInt(7, book.pages)
        statement.setString(8, book.genre)
        statement.setString(9, book.format)
        statement.setBoolean(10, book.available)
        statement.setTimestamp(11, Timestamp.valueOf(book.createdAt))

        statement.executeUpdate()
    }

    override suspend fun updateBook(oldTitle: String, updatedBook: Book): Boolean = withContext(Dispatchers.IO) {
        val statement = connection.prepareStatement(UPDATE_BOOK_BY_TITLE)
        statement.setString(1, updatedBook.title)
        statement.setString(2, updatedBook.description)
        statement.setString(3, updatedBook.author)
        statement.setString(4, updatedBook.publisher)
        statement.setInt(5, updatedBook.publicationYear)
        statement.setString(6, updatedBook.language)
        statement.setInt(7, updatedBook.pages)
        statement.setString(8, updatedBook.genre)
        statement.setString(9, updatedBook.format)
        statement.setBoolean(10, updatedBook.available)
        statement.setTimestamp(11, Timestamp.valueOf(updatedBook.createdAt))
        statement.setString(12, oldTitle)

        return@withContext statement.executeUpdate() > 0
    }

    override suspend fun removeBook(name: String): Boolean = withContext(Dispatchers.IO) {
        val statement = connection.prepareStatement(DELETE_BOOK_BY_TITLE)
        statement.setString(1, name)
        return@withContext statement.executeUpdate() > 0
    }

    private fun toBook(resultSet: java.sql.ResultSet): Book {
        return Book(
            title = resultSet.getString("title"),
            description = resultSet.getString("description"),
            author = resultSet.getString("author"),
            publisher = resultSet.getString("publisher"),
            publicationYear = resultSet.getInt("publication_year"),
            language = resultSet.getString("language"),
            pages = resultSet.getInt("pages"),
            genre = resultSet.getString("genre"),
            format = resultSet.getString("format"),
            available = resultSet.getBoolean("available"),
            createdAt = resultSet.getTimestamp("created_at").toLocalDateTime()
        )
    }

}

