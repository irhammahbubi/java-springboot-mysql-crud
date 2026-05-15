package com.belajar.demo.repository;

import com.belajar.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    // Spring akan otomatis bikin query: SELECT * FROM users WHERE nama LIKE %nama%
    List<User> findByNamaContainingIgnoreCase(String nama);
}