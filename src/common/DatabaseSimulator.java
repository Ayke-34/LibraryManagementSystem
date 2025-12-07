package common;

import entities.Book;
import entities.Member;
import java.util.*;

// Bu sınıf gerçek bir veritabanı olmadığı için oluşturulmuş sahte bir veritabanıdır.
// Yani uygulama çalışırken verileri geçici olarak burada saklarız.
public class DatabaseSimulator {

    // ------------------------------
    // MAP KULLANIMI
    // ------------------------------
    // Map, "ID → Nesne" şeklinde veri tutar.
    // Hızlı erişim sağlar. (Kitabı ID ile bulmak kolay olur)
    private static Map<Integer, Book> bookMap = new HashMap<>();
    private static Map<Integer, Member> memberMap = new HashMap<>();

    // ------------------------------
    // SET KULLANIMI
    // ------------------------------
    // Set, aynı değerin iki kere eklenmesini engeller.
    // ISBN numarasının benzersiz olması gerektiği için Set kullanıyoruz.
    private static Set<String> isbnSet = new HashSet<>();

    // ------------------------------
    // KİTAP EKLEME
    // ------------------------------
    public static void addBook(Book book) {
        bookMap.put(book.getId(), book);      // ID → Kitap
        isbnSet.add(book.getIsbn());          // ISBN'i ekle
    }

    // ID ile kitap bulma
    public static Book getBookById(int id) {
        return bookMap.get(id);
    }

    // ISBN var mı kontrol etme
    public static boolean isIsbnExists(String isbn) {
        return isbnSet.contains(isbn);
    }

    // ------------------------------
    // ÜYE EKLEME
    // ------------------------------
    public static void addMember(Member member) {
        memberMap.put(member.getId(), member);  // ID → Member
    }

    // ID ile üye bulma
    public static Member getMemberById(int id) {
        return memberMap.get(id);
    }

    // Tüm kitapları döndürür
    public static Collection<Book> getAllBooks() {
        return bookMap.values();
    }

    // Tüm üyeleri döndürür
    public static Collection<Member> getAllMembers() {
        return memberMap.values();
    }
}

