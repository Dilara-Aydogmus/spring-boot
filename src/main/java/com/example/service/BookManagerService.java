package com.example.service;

import com.example.model.Book;
import com.example.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookManagerService {

    private final BookRepository repo;

    public BookManagerService(BookRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public Book add(String title, String author) {
        return repo.save(new Book(title, author));
    }

    @Transactional(readOnly = true)
    public List<Book> list() {
        return repo.findAll();
    }

    @Transactional(readOnly = true)
    public Book get(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Transactional
    public boolean updateTitle(Long id, String newTitle) {
        Book b = repo.findById(id).orElse(null);
        if (b == null) return false;
        b.setTitle(newTitle);
        repo.save(b);
        return true;
    }

    @Transactional
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
