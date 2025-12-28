package com.examly.springapp.service;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.repository.RoomCategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomCategoryServiceImpl implements RoomCategoryService {

    @Autowired
    private RoomCategoryRepo repo;

    public RoomCategory save(RoomCategory category) {
        return repo.save(category);
    }

    public List<RoomCategory> findAll() {
        return repo.findAll();
    }

    public RoomCategory findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public RoomCategory update(Long id, RoomCategory category) {
        RoomCategory existing = repo.findById(id).orElse(null);
        if (existing == null) return null;
        existing.setCategoryName(category.getCategoryName());
        return repo.save(existing);
    }

    public Page<RoomCategory> getPage(int page, int size) {
        return repo.findAll(PageRequest.of(page, size, Sort.by("categoryId")));
    }

    @Override
    public List<RoomCategory> getAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAll'");
    }

    @Override
    public RoomCategory getById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getById'");
    }
}
