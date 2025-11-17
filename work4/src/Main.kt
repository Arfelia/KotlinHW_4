data class Book(
    var title: String,
    var author: String,
    var rating: Double // от 0 до 5
)

// Класс библиотеки
class Library {
    private val books: MutableList<Book> = mutableListOf()

    // Добавление книги
    fun addBook(title: String, author: String, rating: Double) {
        val book = Book("", "", 0.0).apply {
            this.title = title
            this.author = author
            this.rating = rating
        }
        books.add(book)
        println("Книга '${book.title}' добавлена в библиотеку.")
    }

    // Удаление книги
    fun removeBook(title: String) {
        val book = books.find { it.title == title }
        book?.let {
            books.remove(it)
            println("Книга '${it.title}' удалена из библиотеки.")
        } ?: println("Книга '$title' не найдена.")
    }

    // Поиск книги по названию
    fun findBook(title: String) {
        val found = books.filter { it.title.contains(title, ignoreCase = true) }
            .find { it.title.equals(title, ignoreCase = true) }

        found?.also {
            println("Найдена книга: ${it.title} — ${it.author}, рейтинг: ${it.rating}")
        } ?: println("Книга '$title' не найдена.")
    }

    // Печать каталога
    fun printCatalog() {
        books.run {
            if (isEmpty()) {
                println("Каталог пуст.")
            } else {
                println("Каталог библиотеки:")
                forEach { println("• ${it.title} — ${it.author}, рейтинг: ${it.rating}") }
            }
        }
    }

    // Средний рейтинг
    fun averageRating() {
        if (books.isEmpty()) {
            println("Нет книг для вычисления среднего рейтинга.")
            return
        }
        val avg = with(books) { map { it.rating }.average() }
        println("Средний рейтинг всех книг: %.2f".format(avg))
    }
}

// Демонстрация
fun main() {
    val library = Library()

    // Добавление книг
    library.addBook("Война и мир", "Лев Толстой", 4.8)
    library.addBook("Преступление и наказание", "Фёдор Достоевский", 4.6)
    library.addBook("Мастер и Маргарита", "Михаил Булгаков", 4.9)

    println()

    // Печать каталога
    library.printCatalog()
    println()

    // Поиск книги
    library.findBook("Мастер и Маргарита")
    library.findBook("Идиот")
    println()

    // Удаление книги
    library.removeBook("Преступление и наказание")
    library.printCatalog()
    println()

    // Средний рейтинг
    library.averageRating()
}
