package com.library.controller;

import com.library.entity.Patron;
import com.library.service.PatronService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/patrons")
public class PatronController {
    private final PatronService patronService;
    public PatronController(PatronService patronService) { this.patronService = patronService; }

    @GetMapping
    public List<Patron> getAll() { return patronService.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Patron> getById(@PathVariable Long id) {
        return ResponseEntity.ok(patronService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Patron> create(@RequestBody Patron patron) {
        return ResponseEntity.ok(patronService.save(patron));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Patron> update(@PathVariable Long id, @RequestBody Patron patron) {
        return ResponseEntity.ok(patronService.update(id, patron));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        patronService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
