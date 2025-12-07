package ui;

import business.BookManager;
import business.MemberManager;
import entities.Book;
import entities.Member;

import javax.swing.*;
import java.awt.*;

// MainFrame, uygulamanın ana penceresidir.
// Yani kullanıcı programı açtığında gördüğü ekran burasıdır.
public class MainFrame extends JFrame {

    // İş mantığını yöneten sınıflar (kitap ve üye yöneticileri)
    private BookManager bookManager;
    private MemberManager memberManager;

    // Constructor: Ana ekran oluşturulduğunda çalışan yer.
    public MainFrame() {

        // İş yöneticilerini oluşturuyoruz.
        // UI --> Manager --> Repository zinciri burada başlar.
        bookManager = new BookManager();
        memberManager = new MemberManager();

        // Pencere özelliklerini ayarlıyoruz.
        setTitle("Library Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // ekranın ortasında açılır

        // Menü bar'ı oluşturuyoruz (Kitaplar - Üyeler)
        createMenuBar();

        // Ana panel
        JPanel mainPanel = new JPanel(new BorderLayout());

        // Kullanıcıya hoş geldin yazısı
        JLabel welcomeLabel = new JLabel("Welcome to the Library Management System", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(welcomeLabel, BorderLayout.CENTER);

        // Paneli pencereye ekliyoruz
        add(mainPanel);
    }

    // Menü bar oluşturma fonksiyonu
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // ------------------------------
        // Kitap Menüsü
        // ------------------------------
        JMenu bookMenu = new JMenu("Books");

        JMenuItem addBookItem = new JMenuItem("Add Book");
        JMenuItem listBooksItem = new JMenuItem("List Book");

        // Menü seçeneklerine tıklanınca ne olacağını belirleme
        addBookItem.addActionListener(e -> showAddBookDialog());
        listBooksItem.addActionListener(e -> showBookListDialog());

        // Kitap menüsüne öğeleri ekleme
        bookMenu.add(addBookItem);
        bookMenu.add(listBooksItem);

        // ------------------------------
        // Üye Menüsü
        // ------------------------------
        JMenu memberMenu = new JMenu("Members");

        JMenuItem addMemberItem = new JMenuItem("Add Members");
        JMenuItem listMembersItem = new JMenuItem("List Members");

        addMemberItem.addActionListener(e -> showAddMemberDialog());
        listMembersItem.addActionListener(e -> showMemberListDialog());

        memberMenu.add(addMemberItem);
        memberMenu.add(listMembersItem);

        // Menü bar'a menüleri ekleme
        menuBar.add(bookMenu);
        menuBar.add(memberMenu);

        // Menü bar'ı pencereye ekleme
        setJMenuBar(menuBar);
    }

    // ---------------------------------------
    // ⭐ ÜYE LİSTELEME – EKSİK OLAN METOT (ÇALIŞIR HALİ)
    // ---------------------------------------
    private void showMemberListDialog() {

        StringBuilder memberList = new StringBuilder("Member List:\n\n");

        // Lambda ile tüm üyeleri yazdırıyoruz
        memberManager.getAllMembers().forEach(member -> {
            memberList.append("ID: ").append(member.getId())
                    .append(" - ").append(member.getName())
                    .append(" (").append(member.getEmail()).append(")")
                    .append("\n");
        });

        // Eğer hiç üye yoksa bilgilendirme yap
        if (memberManager.getAllMembers().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No members found!");
        } else {
            JOptionPane.showMessageDialog(this, memberList.toString());
        }
    }

    // ---------------------------------------
    // KİTAP EKLEME EKRANI
    // ---------------------------------------
    private void showAddBookDialog() {

        // Yeni bir küçük pencere açılır
        JDialog dialog = new JDialog(this, "Add Book", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);

        // İçerik paneli
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

        // Kullanıcıdan bilgi almak için text alanları
        JTextField idField = new JTextField();
        JTextField titleField = new JTextField();
        JTextField authorField = new JTextField();
        JTextField isbnField = new JTextField();

        // Form alanlarını sırayla ekleme
        panel.add(new JLabel("ID:"));
        panel.add(idField);
        panel.add(new JLabel("Title:"));
        panel.add(titleField);
        panel.add(new JLabel("Author:"));
        panel.add(authorField);
        panel.add(new JLabel("ISBN:"));
        panel.add(isbnField);

        // Kaydet butonu
        JButton saveButton = new JButton("Save");

        saveButton.addActionListener(e -> {
            try {
                // Textbox'lardan veri alma
                int id = Integer.parseInt(idField.getText());
                String title = titleField.getText();
                String author = authorField.getText();
                String isbn = isbnField.getText();

                // Yeni kitap nesnesi oluşturma
                Book book = new Book(id, title, author, isbn);

                // İş mantığı: Kitabı manager aracılığıyla ekleme
                bookManager.addBook(book);

                JOptionPane.showMessageDialog(dialog, "Book added successfully!");
                dialog.dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error: " + ex.getMessage());
            }
        });

        panel.add(saveButton);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    // ---------------------------------------
    // KİTAP LİSTELEME EKRANI
    // ---------------------------------------
    private void showBookListDialog() {

        // Kitap listesini metin olarak oluşturuyoruz
        StringBuilder bookList = new StringBuilder("Book List:\n\n");

        // LAMBDA ile kitapları tek tek yazdırma
        bookManager.getAllBooks().forEach(book -> {
            bookList.append("ID: ").append(book.getId())
                    .append(" - ").append(book.getTitle())
                    .append(" (").append(book.getAuthor()).append(")")
                    .append(" - ").append(book.isAvailable() ? "Available" : "Borrowed")
                    .append("\n");
        });

        // Listeyi mesaj kutusunda gösterme
        JOptionPane.showMessageDialog(this, bookList.toString());
    }

    private void showAddMemberDialog() {
        JDialog dialog = new JDialog(this, "Add Member", true);
        dialog.setSize(400, 250);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();

        panel.add(new JLabel("ID:"));
        panel.add(idField);
        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);

        JButton saveButton = new JButton("Save");

        saveButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                String email = emailField.getText();

                Member member = new Member(id, name, email);
                memberManager.addMember(member);

                JOptionPane.showMessageDialog(dialog, "Member added successfully!");
                dialog.dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error: " + ex.getMessage());
            }
        });

        panel.add(saveButton);

        dialog.add(panel);
        dialog.setVisible(true);
    }

}
