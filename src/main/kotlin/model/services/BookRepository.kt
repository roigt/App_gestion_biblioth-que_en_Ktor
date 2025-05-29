package com.lib.model.services

import com.lib.model.Book

interface BookRepository {
     suspend fun allBooks(): List<Book>
     suspend fun findBookByName(name: String): Book?
     suspend fun addBook(book: Book): Unit
     suspend fun removeBook(name: String): Boolean
     suspend fun updateBook(oldTitle: String, updatedBook: Book): Boolean
}