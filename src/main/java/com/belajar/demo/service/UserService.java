package com.belajar.demo.service;

import com.belajar.demo.model.User;
import com.belajar.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;


    public User ambilUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User tidak ditemukan"));
    }

    public void hapusUser(Long id) {
        userRepository.deleteById(id);
    }


    public List<User> ambilSemuaUser() {
        return userRepository.findAll();
    }

    // Tambahkan fungsi ini di dalam class UserService
    public List<User> cariUserBerdasarkanNama(String nama) {
        return userRepository.findByNamaContainingIgnoreCase(nama);
    }

    public User simpanUser(User user) {
        return userRepository.save(user);
    }
}