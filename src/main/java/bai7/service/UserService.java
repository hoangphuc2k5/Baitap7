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
public interface UserService {
    
    List<User> findAll();
    
    Optional<User> findById(Integer id);
    
    User save(User user);
    
    void deleteById(Integer id);
    
    List<User> findByUsernameContaining(String username);
    
    List<User> findByFullnameContaining(String fullname);
    
    List<User> findByEmailContaining(String email);
    
    Page<User> findAll(Pageable pageable);
    
    Page<User> findByUsernameContaining(String username, Pageable pageable);
    
    Page<User> findByFullnameContaining(String fullname, Pageable pageable);
    
    Page<User> findByEmailContaining(String email, Pageable pageable);
    
    User findByUsername(String username);
    
    User findByEmail(String email);
}