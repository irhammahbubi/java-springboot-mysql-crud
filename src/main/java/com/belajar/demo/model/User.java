package com.belajar.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank; // Tambahkan import ini

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nama tidak boleh kosong")
    private String nama;

    @NotBlank(message = "Peran tidak boleh kosong")
    private String peran;

    public User() {}

    public User(String nama, String peran) {
        this.nama = nama;
        this.peran = peran;
    }

    // Getter & Setter tetap sama seperti punyamu...
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getPeran() { return peran; }
    public void setPeran(String peran) { this.peran = peran; }
}