package com.examly.springapp.controller;

import com.examly.springapp.model.Room;
import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.service.RoomService;
import com.examly.springapp.service.RoomCategoryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    @Autowired
    private RoomService service;

    @Autowired
    private RoomCategoryService categoryService;

    @PostMapping
    public ResponseEntity<?> add(@RequestBody Room room) {

        if (room.getRoomCategory() != null &&
            room.getRoomCategory().getCategoryId() != null) {

            RoomCategory category =
                    categoryService.findById(room.getRoomCategory().getCategoryId());

            room.setRoomCategory(category);
        }

        return new ResponseEntity<>(service.save(room), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        List<Room> rooms = service.findAll();
        if (rooms.isEmpty())
            return ResponseEntity.noContent().build();  
        return ResponseEntity.ok(rooms);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Room room = service.findById(id);
        if (room == null)
            return ResponseEntity.notFound().build();    
        return ResponseEntity.ok(room);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id,
                                    @RequestBody Room room) {

        if (room.getRoomCategory() != null &&
            room.getRoomCategory().getCategoryId() != null) {

            RoomCategory category =
                    categoryService.findById(room.getRoomCategory().getCategoryId());

            room.setRoomCategory(category);
        }

        Room updated = service.update(id, room);
        if (updated == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(updated);
    }


    
    @GetMapping("/category/{name}")
    public ResponseEntity<?> getByCategory(@PathVariable String name) {
        List<Room> rooms = service.findByCategoryName(name);
        if (rooms.isEmpty())
            return ResponseEntity.noContent().build();
        return ResponseEntity.ok(rooms);
    }

    
    @GetMapping("/number/{number}")
    public ResponseEntity<?> getByRoomNumber(@PathVariable String number) {
        List<Room> rooms = service.findByRoomNumber(number);
        if (rooms.isEmpty())
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No room found with number: " + number);
        return ResponseEntity.ok(rooms);
    }
}
