package com.examly.springapp.service;

import com.examly.springapp.model.Guest;
import java.util.List;

public interface GuestService {
    Guest save(Guest guest);
    List<Guest> findAll();
    Guest findById(Long id);
    Guest update(Long id, Guest guest);
    List<Guest> findByPhone(String phone);
    List<Guest> findByEmail(String email);
}
