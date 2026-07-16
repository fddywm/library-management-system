package com.library.service;

import com.library.entity.Patron;
import com.library.repository.PatronRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PatronService {
    private final PatronRepository patronRepository;
    public PatronService(PatronRepository patronRepository) {
        this.patronRepository = patronRepository;
    }

    public List<Patron> findAll() { return patronRepository.findAll(); }
    public Patron findById(Long id) {
        return patronRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Patron not found: " + id));
    }
    public Patron save(Patron patron) { return patronRepository.save(patron); }
    public Patron update(Long id, Patron patron) {
        Patron existing = findById(id);
        existing.setName(patron.getName());
        existing.setPhone(patron.getPhone());
        existing.setEmail(patron.getEmail());
        return patronRepository.save(existing);
    }
    public void delete(Long id) { patronRepository.deleteById(id); }
}
