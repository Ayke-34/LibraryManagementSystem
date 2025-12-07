package dataAccess;

import java.util.List;

// IRepository<T> bir "generic interface"tir.
// Yani T yerine hangi türü yazarsan bu interface o tür için çalışır.
// Örn: IRepository<Book> → kitaplar için
//      IRepository<Member> → üyeler için

public interface IRepository<T> {

    // Bir öğe eklemek için kullanılacak metot.
    // "T item" demek: hangi türle çalışıyorsak onu ekle.
    void add(T item);

    // ID'si verilen bir öğeyi silmek için kullanılır.
    void delete(int id);

    // ID'ye göre bir öğe bulmak için kullanılır.
    // Bulduğu nesneyi T türünde geri döndürür.
    T getById(int id);

    // T türünde tüm öğeleri liste halinde döndürür.
    List<T> getAll();
}
