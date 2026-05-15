package com.belajar.demo.controller;

import com.belajar.demo.model.User;
import com.belajar.demo.service.UserService;
import jakarta.validation.Valid; // TAMBAHAN: Untuk validasi
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // 1. Ambil Semua Data (Sudah ada)
    @GetMapping
    public List<User> getAll() {
        return userService.ambilSemuaUser();
    }

    @GetMapping("/search")
    public List<User> search(@RequestParam String nama) {
        return userService.cariUserBerdasarkanNama(nama);
    }

    // 2. Tambah Data + Validasi (TAMBAHAN @Valid)
    @PostMapping
    public User create(@Valid @RequestBody User user) {
        return userService.simpanUser(user);
    }

    // 3. Update Data (TAMBAHAN BARU)
    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @Valid @RequestBody User userDetails) {
        // Kita cari dulu usernya, lalu update isinya
        User user = userService.ambilUserById(id);
        user.setNama(userDetails.getNama());
        user.setPeran(userDetails.getPeran());

        return userService.simpanUser(user);
    }

    // 4. Hapus Data (TAMBAHAN BARU)
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        userService.hapusUser(id);
        return "User dengan ID " + id + " berhasil dihapus!";
    }
}