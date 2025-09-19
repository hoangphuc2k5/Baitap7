package bai7.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bai7.Controller.*;
import bai7.entity.*;
import bai7.service.CategoryService;
import bai7.service.UserService;

import bai7.repository.*;

public interface CategoryService {
    
    List<Category> findAll();
    
    Optional<Category> findById(Integer id);
    
    Optional<Category> findByIdWithVideos(Integer id);
    
    Category save(Category category);
    
    void deleteById(Integer id);
    
    List<Category> findByCategoryNameContaining(String name);
    
    Page<Category> findAll(Pageable pageable);
    
    Page<Category> findByCategoryNameContaining(String name, Pageable pageable);
}