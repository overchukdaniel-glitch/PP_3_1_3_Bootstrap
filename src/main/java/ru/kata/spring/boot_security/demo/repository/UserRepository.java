package ru.kata.spring.boot_security.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.kata.spring.boot_security.demo.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Поиск по email
    User findByEmail(String email);

    // Поиск по login
    User findByLogin(String login);

    // Поиск по email ИЛИ login (главный метод для логина)
    @Query("SELECT u FROM User u WHERE u.email = :identifier OR u.login = :identifier")
    User findByIdentifier(@Param("identifier") String identifier);

    // Проверка существования
    boolean existsByEmail(String email);
    boolean existsByLogin(String login);
}