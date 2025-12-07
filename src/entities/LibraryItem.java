package entities;

// LibraryItem soyut (abstract) bir sınıf.
// Bu sınıf tek başına nesne olarak kullanılmaz.
// Book gibi alt sınıflar için temel bir kalıptır.
public abstract class LibraryItem {

    // protected: Bu değişkenlere alt sınıflar (Book gibi) ulaşabilir.
    protected int id;
    protected String title;
    protected boolean isAvailable; // Ürünün ödünç verilebilir durumda olup olmadığını tutar.

    // Constructor (kurucu metod)
    // Yeni bir kütüphane öğesi oluşturulurken id ve title değerlerini alır.
    // isAvailable başlangıçta true olarak atanır (başta her kitap müsaittir).
    public LibraryItem(int id, String title) {
        this.id = id;
        this.title = title;
        this.isAvailable = true;
    }

    // Abstract metod: Bu metodun içi burada olmaz.
    // Alt sınıflar (Book gibi) bu metodu kendine göre doldurur.
    // Örn: Book → "Book" döndürür.
    public abstract String getItemType();

    // Getter ve Setter'lar:
    // Bu metotlar değişkenlere kontrollü erişim sağlar.
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}
