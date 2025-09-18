package com.example;

import com.example.model.Book;
import com.example.service.BookManagerService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DemoRunner implements CommandLineRunner {

    private final BookManagerService library;

    public DemoRunner(BookManagerService library) {
        this.library = library;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== DemoRunner başlıyor ===");

        // Servise list() çağırısı yapar. Servis alt tarafta BookRepository.findAll() çağırır
        List<Book> initial = library.list();
        System.out.println("Başlangıç (kayıt sayısı): " + (initial == null ? 0 : initial.size()));
        if (initial == null || initial.isEmpty()) {
            System.out.println("  (kayıt yok)");
        } else {
            for (Book b : initial) {
                System.out.println("  " + b);
            }
        }

        System.out.println("\n=== Yeni kitaplar ekleniyor ===");
        Book book1 = library.add("1984", "George Orwell");
        Book book2 = library.add("Brave New World", "Aldous Huxley");
        Book book3 = library.add("Clean Code", "Robert C. Martin");

        System.out.println("Eklendi:");
        System.out.println("  " + book1);
        System.out.println("  " + book2);
        System.out.println("  " + book3);

        System.out.println("\n=== Tüm kayıtlar ===");
        List<Book> all = library.list();
        if (all == null || all.isEmpty()) {
            System.out.println("  (kayıt yok)");
        } else {
            for (Book bk : all) {
                System.out.println("  " + bk);
            }
        }

        System.out.println("\n=== ID ile arama ===");
        Long idToFind = book1.getId();
        Book found = library.get(idToFind);
        if (found != null) {
            System.out.println("ID=" + idToFind + " bulundu: " + found);
        } else {
            System.out.println("ID=" + idToFind + " bulunamadı");
        }

        System.out.println("\n=== Güncelleme (başlık değiştir) ===");
        boolean updated = library.updateTitle(book1.getId(), "Nineteen Eighty-Four");
        System.out.println("Güncelleme başarılı mı? " + updated);
        System.out.println("Güncel: " + library.get(book1.getId()));

        System.out.println("\n=== Silme ===");
        System.out.println("Siliniyor ID=" + book2.getId());
        library.delete(book2.getId());

        System.out.println("\n=== Son liste ===");
        List<Book> finalList = library.list();
        if (finalList == null || finalList.isEmpty()) {
            System.out.println("  (kayıt yok)");
        } else {
            for (Book bk : finalList) {
                System.out.println("  " + bk);
            }
        }

        System.out.println("\n=== DemoRunner tamamlandı ===");
    }
}
