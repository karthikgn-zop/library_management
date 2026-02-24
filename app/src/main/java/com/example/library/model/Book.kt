package com.example.library.model
import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDate
class Book(private val bookId:Int, private val title:String){
    private var available: Boolean=true
    private var borrowedBy: User?=null
    private var borrowDate: LocalDate?=null
    fun getBookId(): Int =bookId
    fun getTitle(): String=title
    fun getAvailability(): Boolean=available
    fun getBorrowedBy(): User?=borrowedBy
    fun getBorrowDate(): LocalDate?=borrowDate
    @RequiresApi(Build.VERSION_CODES.O)
    fun lend(user: User):Boolean{
        return if(available){
            available=false
            borrowedBy=user
            borrowDate=LocalDate.now()
            true
        }
        else{
            false
        }
    }
    fun returnBook():Boolean{
        return if(!available){
            available=true
            borrowedBy=null
            borrowDate=null
            true
        }
        else{
            false
        }
    }
}