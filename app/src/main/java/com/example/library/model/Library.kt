package com.example.library.model
import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDate
import java.time.temporal.ChronoUnit
class Library {

    private val users = mutableListOf<User>()
    private val books = mutableListOf<Book>()

    fun registerUser(userId: Int, name: String): String {
        if (users.any { it.getUserId() == userId }) {
            return "User already registered"
        }

        users.add(User(userId, name))
        return "User registered successfully"
    }

    fun addBook(bookId: Int, title: String) {
        books.add(Book(bookId, title))
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun lendBook(bookId: Int, userId: Int): String {

        val book = books.find { it.getBookId() == bookId }
            ?: return "Book not registered"

        val user = users.find { it.getUserId() == userId }
            ?: return "User not registered"

        if (!user.canBorrow()) {
            return "Borrow limit reached"
        }

        return if (book.lend(user)) {
            user.borrowBook(book)
            "${book.getTitle()} lent successfully to ${user.getName()}"
        } else {
            "Book already borrowed"
        }
    }

    fun returnBook(bookId: Int): String {

        val book = books.find { it.getBookId() == bookId }
            ?: return "Book not registered"

        if (book.getAvailability()) {
            return "Book not borrowed"
        }

        val user = book.getBorrowedBy()

        return if (book.returnBook()) {
            user?.returnBook(book)
            "Book returned successfully"
        } else {
            "Book not borrowed"
        }
    }

    fun getBooks(): List<Book> {
        return books
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun showOverdueBooks(): String {

        val today = LocalDate.now()
        val result = StringBuilder()

        books.forEach { book ->
            if (!book.getAvailability()) {
                val borrowDate = book.getBorrowDate()
                if (borrowDate != null) {
                    val days = ChronoUnit.DAYS.between(borrowDate, today)
                    if (days > 1) {
                        result.append(
                            "Book: ${book.getTitle()}, " +
                                    "Borrowed By: ${book.getBorrowedBy()?.getName()}, " +
                                    "Days: $days\n"
                        )
                    }
                }
            }
        }

        return if (result.isEmpty()) {
            "No overdue books"
        } else {
            result.toString()
        }
    }

    fun statistics(): String {

        val totalBooks = books.size
        val availableBooks = books.count { it.getAvailability() }
        val borrowedBooks = totalBooks - availableBooks
        val totalUsers = users.size

        return """
            Library Statistics
            Total Books: $totalBooks
            Available Books: $availableBooks
            Borrowed Books: $borrowedBooks
            Total Users: $totalUsers
        """.trimIndent()
    }
}