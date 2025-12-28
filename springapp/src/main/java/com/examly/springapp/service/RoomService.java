package com.examly.springapp.service;

import com.examly.springapp.model.Room;
import java.util.List;

public interface RoomService {
    Room save(Room room);
    List<Room> getAll();
    Room getById(Long id);
    Room update(Long id, Room room);
    List<Room> getByRoomNumber(String number);
    List<Room> getByCategoryName(String name);
    List<Room> findAll();
    Room findById(Long id);
    List<Room> findByCategoryName(String name);
    List<Room> findByRoomNumber(String number);
}
