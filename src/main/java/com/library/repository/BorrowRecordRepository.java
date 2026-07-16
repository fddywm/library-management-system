package com.library.repository;

import com.library.entity.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {
    List<BorrowRecord> findByBookId(Long bookId);
    List<BorrowRecord> findByPatronId(Long patronId);
    List<BorrowRecord> findByPatronIdAndStatus(Long patronId, String status);
    long countByBookIdAndStatus(Long bookId, String status);
}
