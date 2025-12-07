package dataAccess;

import entities.Book;
import java.util.ArrayList;
import java.util.List;

// BookRepository, kitapları saklamak ve yönetmek için kullanılır.
// IRepository<Book> interface'ini implement ederek interface'teki kuralların hepsini uygular.
public class BookRepository implements IRepository<Book> {

    // Kitapları bellekte tutan liste.
    // Gerçek bir veritabanı olmadığı için kitaplar geçici olarak burada saklanır.
    private List<Book> books = new ArrayList<>();

    // Kitap ekleme işlemi.
    // IRepository'deki "add" metodunun kitap versiyonudur.
    @Override
    public void add(Book book) {
        books.add(book);
    }

    // ID'ye göre kitap silme.
    // removeIf → liste içinde şartı sağlayan elemanları silen kısa bir Java fonksiyonudur.
    @Override
    public void delete(int id) {
        books.removeIf(book -> book.getId() == id);
        // Bu satır lambda ifadesidir: "id'si eşleşen kitabı sil"
    }

    // ID ile kitap arama.
    // stream() + filter() → listedeki elemanları süzmeye yarar.
    // findFirst() → ilk bulduğu kitabı döndürür.
    // orElse(null) → hiçbir şey bulamazsa null döner.
    @Override
    public Book getById(int id) {
        return books.stream()
                .filter(book -> book.getId() == id)  // id eşleşirse seç
                .findFirst()                         // ilk eşleşeni al
                .orElse(null);                       // yoksa null döndür
    }

    // Tüm kitapları döndürür.
    // new ArrayList<>(books) → dışarıya liste verilirken güvenlik için kopyası gönderilir.
    @Override
    public List<Book> getAll() {
        return new ArrayList<>(books);
    }
}
