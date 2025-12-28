package com.examly.springapp.service;

import com.examly.springapp.model.Room;
import com.examly.springapp.repository.RoomRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomServiceImpl implements RoomService {

    @Autowired
    private RoomRepo repo;

    @Override
    public Room save(Room room) {
        return repo.save(room);
    }

    @Override
    public List<Room> findAll() {
        return repo.findAll();
    }

    @Override
    public Room findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Room update(Long id, Room room) {
        Room existing = repo.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setRoomNumber(room.getRoomNumber());
        existing.setPricePerNight(room.getPricePerNight());
        existing.setAvailable(room.isAvailable());
        existing.setRoomCategory(room.getRoomCategory());

        return repo.save(existing);
    }

    @Override
    public List<Room> findByCategoryName(String name) {
        return repo.findByRoomCategory_CategoryName(name);
    }

    @Override
    public List<Room> findByRoomNumber(String number) {
        return repo.findByRoomNumber(number);
    }

    @Override
    public List<Room> getAll() {
     
        throw new UnsupportedOperationException("Unimplemented method 'getAll'");
    }

    @Override
    public Room getById(Long id) {
      
        throw new UnsupportedOperationException("Unimplemented method 'getById'");
    }

    @Override
    public List<Room> getByRoomNumber(String number) {
   
        throw new UnsupportedOperationException("Unimplemented method 'getByRoomNumber'");
    }

    @Override
    public List<Room> getByCategoryName(String name) {
      
        throw new UnsupportedOperationException("Unimplemented method 'getByCategoryName'");
    }
}
