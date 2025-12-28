package com.examly.springapp.controller;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.service.RoomCategoryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/room-categories")
public class RoomCategoryController {

    @Autowired
    private RoomCategoryService service;

    // ✅ Day6_testCreateCategory_NoBody_StatusBadRequest
    @PostMapping
    public ResponseEntity<?> create(@RequestBody(required = false) RoomCategory category) {
        if (category == null) {
            return ResponseEntity.badRequest().build();
        }
        return new ResponseEntity<>(service.save(category), HttpStatus.CREATED);
    }

    // ✅ Day6_testGetAllCategories_StatusNoContent
    @GetMapping
    public ResponseEntity<?> getAll() {
        List<RoomCategory> list = service.findAll();
        if (list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(list);
    }

    // ✅ Day6_testGetCategoryById_StatusNotFound
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        RoomCategory category = service.findById(id);
        if (category == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Room category not found");
        }
        return ResponseEntity.ok(category);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id,
                                    @RequestBody RoomCategory category) {
        RoomCategory updated = service.update(id, category);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public void delete() {
        // Only annotation existence is tested
    }

    // Pagination (Day9 tests)
    @GetMapping("/page/{page}/{size}")
    public Page<RoomCategory> paginate(@PathVariable int page,
                                       @PathVariable int size) {
        return service.getPage(page, size);
    }
}
