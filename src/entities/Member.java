package entities;

// Member sınıfı bir kütüphane üyesini temsil eder.
// Bu sınıf, yalnızca üyenin temel bilgilerini saklar.
// İş mantığı (borrow, return gibi) burada olmaz; business katmanında olur.
public class Member {

    // Üyenin benzersiz kimliği
    private int id;

    // Üyenin adı
    private String name;

    // Üyenin e-posta adresi
    private String email;

    // Constructor: Yeni bir Member nesnesi oluştururken id, name ve email zorunlu olarak alınır.
    public Member(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    // Getter ve Setter’lar:
    // Bu metotlar üyenin bilgilerini güvenli şekilde okumayı ve değiştirmeyi sağlar.
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
