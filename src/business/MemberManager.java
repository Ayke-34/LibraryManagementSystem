package business;

import dataAccess.MemberRepository;
import entities.Member;
import java.util.List;
import java.util.stream.Collectors;

// MemberManager, üyelerle ilgili tüm iş mantığını yöneten sınıftır.
// UI ile repository arasında bağlantı kurar.
public class MemberManager {

    // Üye verilerini yöneten repository
    private MemberRepository memberRepository;

    // Constructor: MemberManager oluşturulduğunda MemberRepository de oluşturulur.
    public MemberManager() {
        this.memberRepository = new MemberRepository();
    }

    // ---------------------
    // Üye ekleme işlemi
    // ---------------------
    public void addMember(Member member) {
        memberRepository.add(member);
    }

    // ---------------------
    // Üye silme işlemi
    // ---------------------
    public void deleteMember(int id) {
        memberRepository.delete(id);
    }

    // ---------------------
    // ID ile üye bulma
    // ---------------------
    public Member getMember(int id) {
        return memberRepository.getById(id);
    }

    // ---------------------
    // Tüm üyeleri listeleme
    // ---------------------
    public List<Member> getAllMembers() {
        return memberRepository.getAll();
    }

    // ------------------------------------------------
    // 🔥 LAMBDA KULLANIMI — isme göre üye arama
    // ------------------------------------------------
    // contains → ismin içinde geçen metni arar
    // toLowerCase → büyük/küçük harf farkı olmasın diye
    public List<Member> searchByName(String name) {
        return memberRepository.getAll().stream()
                .filter(member -> member.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }
}
