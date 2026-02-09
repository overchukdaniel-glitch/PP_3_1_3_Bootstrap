package ru.kata.spring.boot_security.demo.service;

import ru.kata.spring.boot_security.demo.entity.User;

import java.util.List;

public interface UserService {
    void save(User user);
    User findById(Long userId);
    List<User> findAll();
    void update(User user);
    void delete(Long userId);
    User findUserByIdentifier(String identifier); // Уже есть
    User findUserByUsername(String username); // Добавляем этот метод
}