package ru.kata.spring.boot_security.demo.service;

import ru.kata.spring.boot_security.demo.entity.User;

public interface PasswordService {
    String encodePassword(String rawPassword);
    void encodeUserPassword(User user, String rawPassword);
    boolean matches(String rawPassword, String encodedPassword);
}