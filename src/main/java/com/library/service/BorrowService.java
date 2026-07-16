package com.library.service;

import com.library.entity.*;
import com.library.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
public class BorrowService {
    private final BorrowRecordRepository borrowRecordRepository;
    private final BookRepository bookRepository;
    private final PatronRepository patronRepository;

    public BorrowService(BorrowRecordRepository brr, BookRepository br, PatronRepository pr) {
        this.borrowRecordRepository = brr;
        this.bookRepository = br;
        this.patronRepository = pr;
    }

    public List<BorrowRecord> findAll() { return borrowRecordRepository.findAll(); }

    public List<BorrowRecord> findByPatron(Long patronId) {
        return borrowRecordRepository.findByPatronId(patronId);
    }

    @Transactional
    public BorrowRecord borrowBook(Long bookId, Long patronId) {
        Book book = bookRepository.findById(bookId)
            .orElseThrow(() -> new RuntimeException("Book not found"));
        Patron patron = patronRepository.findById(patronId)
            .orElseThrow(() -> new RuntimeException("Patron not found"));

        if (book.getAvailableCopies() <= 0) {
            throw new RuntimeException("No available copies");
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        BorrowRecord record = new BorrowRecord();
        record.setBook(book);
        record.setPatron(patron);
        record.setBorrowDate(LocalDate.now());
        record.setDueDate(LocalDate.now().plusDays(30));
        record.setStatus("BORROWED");
        return borrowRecordRepository.save(record);
    }

    @Transactional
    public BorrowRecord returnBook(Long recordId) {
        BorrowRecord record = borrowRecordRepository.findById(recordId)
            .orElseThrow(() -> new RuntimeException("Record not found"));
        record.setReturnDate(LocalDate.now());
        record.setStatus("RETURNED");

        Book book = record.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        return borrowRecordRepository.save(record);
    }

    public List<BorrowRecord> getPatronBorrows(Long patronId) {
        return borrowRecordRepository.findByPatronId(patronId);
    }
}
