package com.belajar.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice // Anotasi ini membuat class ini jadi 'pengawas' error di seluruh aplikasi
public class GlobalExceptionHandler {

    // 1. Menangani error jika data tidak ditemukan (Runtime)
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Object> handleRuntime(RuntimeException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("status", "Gagal");
        body.put("pesan", ex.getMessage());

        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }

    // 2. Menangani error validasi (Misal: nama/peran kosong)
    @ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleValidation(org.springframework.web.bind.MethodArgumentNotValidException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("status", "Error Validasi");
        body.put("pesan", "Data yang kamu kirim tidak lengkap!");

        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }
}