import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import com.example.library.model.Library
import com.example.library.model.Book


class LibraryViewModel : ViewModel() {

    private val library = Library()

    init {
        library.addBook(1, "Book 1")
        library.addBook(2, "Book 2")
        library.addBook(3, "Book 3")
    }

    fun registerUser(id: Int, name: String): String {
        return library.registerUser(id, name)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun lendBook(bookId: Int, userId: Int): String {
        return library.lendBook(bookId, userId)
    }

    fun returnBook(bookId: Int): String {
        return library.returnBook(bookId)
    }

    fun getBooks(): List<Book> {
        return library.getBooks()
    }

    fun getStatistics(): String {
        return library.statistics()
    }
    @RequiresApi(Build.VERSION_CODES.O)

    fun getOverdue(): String {
        return library.showOverdueBooks()
    }
}


