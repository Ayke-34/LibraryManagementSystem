package entities;

// Book sınıfı, LibraryItem sınıfından miras alır.
// Yani LibraryItem'daki id, title, isAvailable özellikleri Book sınıfında hazır gelir.
// Bu sınıf, bir kitabın kendine özel bilgilerini ekler.
public class Book extends LibraryItem {

    // Bir kitaba özel ekstra bilgiler:
    private String author;  // yazar
    private String isbn;    // kitap ISBN numarası

    // Constructor: Yeni bir Book nesnesi oluşturulduğunda çalışır.
    // super(id, title) → LibraryItem'ın constructor'ını çağırır ve ortak özellikleri ayarlar.
    public Book(int id, String title, String author, String isbn) {
        super(id, title);  // üst sınıftaki id ve title ayarlanıyor
        this.author = author;
        this.isbn = isbn;
    }

    // LibraryItem'daki soyut (abstract) metodu burada dolduruyoruz.
    // Bu kitabın türünü döndürüyor; örn: "Kitap"
    @Override
    public String getItemType() {
        return "Kitap";
    }

    // Getter ve Setter’lar:
    // Kitabın yazarını ve ISBN numarasını kontrollü şekilde okumayı ve değiştirmeyi sağlar.
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
}
