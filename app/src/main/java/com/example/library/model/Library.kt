package com.example.library.model

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import java.time.LocalDate
import java.time.temporal.ChronoUnit

const val TAG = "CAT"

class Library {
    private val users = mutableListOf<User>()
    private val books = mutableListOf<Book>()
    fun registerUser(userId: Int, name: String): String {
        if (users.any { it.getUserId() == userId }) {
            println("User already registered")
            Log.d(TAG, "User already registered")
            return "User already registered"

        } else {
            users.add(User(userId, name))
            println("User registered successfully")
            Log.d(TAG,"User registered successfully")
            return "User registered successfully"
        }
    }

    fun addBook(bookId: Int, title: String) {
        books.add(Book(bookId, title))
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun lendBook(bookId: Int, userId: Int): String {
        val book = books.find { it.getBookId() == bookId }
        val user = users.find { it.getUserId() == userId }
        if (user == null) {
            println("User not registered")
            Log.d(TAG,"User not registered")
            return "User not registered"
        }
        if (book == null) {
            println("Book not registered")
            return "User not registered"
        }
        if (!user.canBorrow()) {
            println("Borrow limit reached")
            return "Borrow limit reached"
        }
        if (book.lend(user)) {
            user.borrowBook(book)
            println("${book.getTitle()} lent successfully")
            println("Book borrowed by ${user.getName()}")
            return "${book.getTitle()} lent successfully\nBook borrowed by ${user.getName()}"
        } else {
            println("Book already borrowed")
            return "Book already borrowed"
        }
    }

    fun returnBook(bookId: Int):String {
        val book = books.find { it.getBookId() == bookId }
        if (book == null) {
            println("Book not registered")
            return "Book not registered"
        }
        if (book.getAvailability()) {
            println("Book not borrowed")
            return "Book not borrowed"
        }
        val user = book.getBorrowedBy()
        if (book.returnBook()) {
            user?.returnBook(book)
            println("Book Returned successfully")
            return "Book Returned successfully"
        } else {
            println("Book not borrowed")
            return "Book not borrowed"
        }
    }

    fun getBooks(): List<Book> {
        return books
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun showOverdueBooks(): String{
        println("Overdue books(1 day):")

        val today = LocalDate.now()
        books.forEach { book ->
            if (!book.getAvailability()) {
                val borrowDate = book.getBorrowDate()
                if (borrowDate != null) {
                    val days = ChronoUnit.DAYS.between(borrowDate, today)
                    if (days > 1) {
                        println(
                            "Book: ${book.getTitle()}, Borrowed By: ${
                                book.getBorrowedBy()?.getName()
                            }, Days: $days"
                        )
                        return "Book: ${book.getTitle()}, Borrowed By: ${
                            book.getBorrowedBy()?.getName()
                        }, Days: $days"
                    }
                }
            }
        }
        return "Overdue books(1 day):"
    }

    fun statistics() :String{
        val totalBooks = books.size
        val availableBooks = books.count { it.getAvailability() }
        val borrowedBooks = totalBooks - availableBooks
        val totalUsers = users.size

        println("Library Statistics")
        println("Total Books: $totalBooks")
        println("Available Books: $availableBooks")

        println("Borrowed By: $borrowedBooks")
        println("Total Users: $totalUsers")

        return "Total Books: $totalBooks\nAvailable Books: $availableBooks\nBorrowed By: $borrowedBooks\nTotal Users: $totalUsers"


    }
}