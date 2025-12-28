package com.examly.springapp.service;

import com.examly.springapp.model.Guest;
import com.examly.springapp.repository.GuestRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GuestServiceImpl implements GuestService {

    @Autowired
    private GuestRepo repo;

    public Guest save(Guest guest) {
        return repo.save(guest);
    }

    public List<Guest> findAll() {
        return repo.findAll();
    }

    public Guest findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Guest update(Long id, Guest guest) {
        Guest existing = repo.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setName(guest.getName());
        existing.setPhone(guest.getPhone());
        existing.setEmail(guest.getEmail());

        return repo.save(existing);
    }

    public List<Guest> findByPhone(String phone) {
        return repo.findByPhone(phone);
    }

    public List<Guest> findByEmail(String email) {
        return repo.findByEmail(email);
    }
}
