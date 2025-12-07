package business;

import dataAccess.BookRepository;
import entities.Book;

import java.util.List;
import java.util.stream.Collectors;

// BookManager, kitaplarla ilgili tüm iş mantığının bulunduğu katmandır.
// Repository ile UI arasında bir köprü görevi görür.
// Yani ekleme-silme-ödünç alma gibi işlemleri burada yaparız.
public class BookManager {

    // BookRepository üzerinden kitaplara erişilir ve yönetilir.
    private final BookRepository bookRepository;

    // Constructor: BookManager oluşturulunca bir BookRepository oluşturulur.
    public BookManager() {
        this.bookRepository = new BookRepository();
    }

    // ---------------------
    // Kitap ekleme işlemi
    // ---------------------
    public void addBook(Book book) {
        bookRepository.add(book);
    }

    // ---------------------
    // Kitap silme işlemi
    // ---------------------
    public void deleteBook(int id) {
        bookRepository.delete(id);
    }

    // ---------------------
    // ID ile kitap bulma
    // ---------------------
    public Book getBook(int id) {
        return bookRepository.getById(id);
    }

    // ---------------------
    // Tüm kitapları listeleme
    // ---------------------
    public List<Book> getAllBooks() {
        return bookRepository.getAll();
    }

    // ---------------------------------------------------------
    // 🔥 LAMBDA KULLANIMI #1 — Müsait kitapları filtreleme
    // ---------------------------------------------------------
    // stream() → listeyi akışa çevirir
    // filter(Book::isAvailable) → sadece uygun olanları seçer
    // collect → yeni liste olarak döndürür
    public List<Book> getAvailableBooks() {
        return bookRepository.getAll().stream()
                .filter(Book::isAvailable)
                .collect(Collectors.toList());
    }

    // ---------------------------------------------------------
    // 🔥 LAMBDA KULLANIMI #2 — Yazara göre arama
    // ---------------------------------------------------------
    // toLowerCase → küçük harfe çevirir (daha kolay arama)
    // contains → içeren kitapları bulur
    public List<Book> searchByAuthor(String author) {
        return bookRepository.getAll().stream()
                .filter(book -> book.getAuthor().toLowerCase().contains(author.toLowerCase()))
                .collect(Collectors.toList());
    }

    // ---------------------
    // Kitap ödünç alma
    // ---------------------
    // Eğer kitap varsa VE müsaitse → isAvailable false yapılır.
    public boolean borrowBook(int bookId) {
        Book book = bookRepository.getById(bookId);

        if (book != null && book.isAvailable()) {
            book.setAvailable(false); // kitap artık meşgul
            return true;
        }

        return false;
    }

    // ---------------------
    // Kitap iade etme
    // ---------------------
    // Eğer kitap varsa VE şu anda müsait değilse → tekrar true yapılır.
    public boolean returnBook(int bookId) {
        Book book = bookRepository.getById(bookId);

        if (book != null && !book.isAvailable()) {
            book.setAvailable(true);
            return true;
        }

        return false;
    }
}
