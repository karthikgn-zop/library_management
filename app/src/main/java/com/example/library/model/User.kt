package com.example.library.model

class User(private val userId:Int, private val name:String){
    private val borrowedBooks=mutableListOf<Book>()
    private val maxB=2
    fun getUserId(): Int = userId
    fun getName(): String = name
    fun canBorrow():Boolean{
        return borrowedBooks.size<maxB
    }
    fun borrowBook(book: Book){
        borrowedBooks.add(book)
    }
    fun returnBook(book: Book){
        borrowedBooks.remove(book)
    }
}