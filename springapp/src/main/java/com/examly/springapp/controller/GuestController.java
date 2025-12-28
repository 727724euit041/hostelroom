package com.examly.springapp.controller;

import com.examly.springapp.model.Guest;
import com.examly.springapp.service.GuestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/guests")
public class GuestController {

    @Autowired
    private GuestService service;

    @PostMapping
    public ResponseEntity<Guest> add(@RequestBody Guest guest) {
        return new ResponseEntity<>(service.save(guest), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Guest>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Guest guest = service.findById(id);
        if (guest == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(guest);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Guest guest) {
        Guest updated = service.update(id, guest);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/phone/{phone}")
    public ResponseEntity<?> byPhone(@PathVariable String phone) {
        List<Guest> guests = service.findByPhone(phone);
        if (guests.isEmpty())
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body("No guest found with phone: " + phone);
        return ResponseEntity.ok(guests);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<List<Guest>> byEmail(@PathVariable String email) {
        return ResponseEntity.ok(service.findByEmail(email));
    }
}
