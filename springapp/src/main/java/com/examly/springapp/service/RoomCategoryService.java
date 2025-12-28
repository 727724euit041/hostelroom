package com.examly.springapp.service;

import com.examly.springapp.model.RoomCategory;
import org.springframework.data.domain.Page;
import java.util.List;

public interface RoomCategoryService {
    RoomCategory save(RoomCategory rc);
    List<RoomCategory> getAll();
    RoomCategory getById(Long id);
    RoomCategory update(Long id, RoomCategory rc);
    Page<RoomCategory> getPage(int page, int size);
    List<RoomCategory> findAll();
    RoomCategory findById(Long id);
}
