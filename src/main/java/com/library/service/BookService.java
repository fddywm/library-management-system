package com.library.service;

import com.library.entity.Book;
import com.library.repository.BookRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {
    private final BookRepository bookRepository;
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> findAll() { return bookRepository.findAll(); }
    public Book findById(Long id) {
        return bookRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Book not found: " + id));
    }
    public Book save(Book book) {
        if (book.getTotalCopies() == null) book.setTotalCopies(1);
        if (book.getAvailableCopies() == null) book.setAvailableCopies(book.getTotalCopies());
        return bookRepository.save(book);
    }
    public Book update(Long id, Book book) {
        Book existing = findById(id);
        existing.setTitle(book.getTitle());
        existing.setAuthor(book.getAuthor());
        existing.setIsbn(book.getIsbn());
        existing.setPublisher(book.getPublisher());
        existing.setPublishYear(book.getPublishYear());
        existing.setCategory(book.getCategory());
        existing.setDescription(book.getDescription());
        if (book.getTotalCopies() != null) {
            int diff = book.getTotalCopies() - existing.getTotalCopies();
            existing.setTotalCopies(book.getTotalCopies());
            existing.setAvailableCopies(existing.getAvailableCopies() + diff);
        }
        return bookRepository.save(existing);
    }
    public void delete(Long id) { bookRepository.deleteById(id); }
    public List<Book> searchByTitle(String keyword) { return bookRepository.findByTitleContaining(keyword); }
    public List<Book> searchByAuthor(String keyword) { return bookRepository.findByAuthorContaining(keyword); }
    public List<Book> findByCategory(String category) { return bookRepository.findByCategory(category); }
}
