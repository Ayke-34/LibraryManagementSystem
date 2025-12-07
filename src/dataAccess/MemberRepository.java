package dataAccess;

import entities.Member;
import java.util.ArrayList;
import java.util.List;

// MemberRepository, üyeleri saklamak ve yönetmek için kullanılan sınıftır.
// IRepository<Member> interface'ini implement ederek interface'teki kuralları uyguluyor.
public class MemberRepository implements IRepository<Member> {

    // Üyeleri bellekte tutan liste.
    // Gerçek bir veritabanı olmadığı için tüm üyeler geçici olarak bu listede saklanır.
    private List<Member> members = new ArrayList<>();

    // Yeni bir üye eklemek için kullanılır.
    @Override
    public void add(Member member) {
        members.add(member);
    }

    // ID'ye göre üye silme işlemi.
    // removeIf → listedeki şartı sağlayan öğeleri tek satırda silen lambda fonksiyonu.
    @Override
    public void delete(int id) {
        members.removeIf(member -> member.getId() == id);
        // Bu satırın anlamı: "ID'si verilen üyenin eşleştiği nesneyi listeden çıkar."
    }

    // ID ile üye arama işlemi.
    // stream() → listeyi akışa çevirir.
    // filter() → koşula göre elemanları süzer.
    // findFirst() → ilk eşleşeni döndürür.
    // orElse(null) → bulunamazsa null döndürür.
    @Override
    public Member getById(int id) {
        return members.stream()
                .filter(member -> member.getId() == id)   // id eşleşen üyeyi bul
                .findFirst()                              // ilk bulduğunu al
                .orElse(null);                            // yoksa null dön
    }

    // Sistemde kayıtlı tüm üyeleri döndürür.
    // new ArrayList<>(members) → listenin dışarıya kopyasını verir.
    // Böylece dışarıdan listeye zarar verilmez.
    @Override
    public List<Member> getAll() {
        return new ArrayList<>(members);
    }
}
