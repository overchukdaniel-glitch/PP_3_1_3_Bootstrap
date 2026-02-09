package ru.kata.spring.boot_security.demo.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.kata.spring.boot_security.demo.entity.User;
import ru.kata.spring.boot_security.demo.repository.UserRepository;

import java.util.List;

@Service
public class UserServiceImpl implements UserService, UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordService passwordService;

    public UserServiceImpl(UserRepository userRepository, PasswordService passwordService) {
        this.userRepository = userRepository;
        this.passwordService = passwordService;
    }

    @Override
    @Transactional
    public void save(User user) {
        // Проверка уникальности email
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists: " + user.getEmail());
        }

        // Проверка уникальности login
        if (userRepository.existsByLogin(user.getLogin())) {
            throw new RuntimeException("Login already exists: " + user.getLogin());
        }

        // Кодируем пароль перед сохранением
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            passwordService.encodeUserPassword(user, user.getPassword());
        }
        userRepository.save(user);
    }

    @Override
    public User findById(Long userId) {
        return userRepository.findById(userId).orElse(null);
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    @Transactional
    public void update(User updatedUser) {
        User existingUser = userRepository.findById(updatedUser.getId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Проверка уникальности email (если изменился)
        if (!existingUser.getEmail().equals(updatedUser.getEmail()) &&
                userRepository.existsByEmail(updatedUser.getEmail())) {
            throw new RuntimeException("Email already exists: " + updatedUser.getEmail());
        }

        // Проверка уникальности login (если изменился)
        if (!existingUser.getLogin().equals(updatedUser.getLogin()) &&
                userRepository.existsByLogin(updatedUser.getLogin())) {
            throw new RuntimeException("Login already exists: " + updatedUser.getLogin());
        }

        // Обновляем поля
        existingUser.setFirstName(updatedUser.getFirstName());
        existingUser.setLastName(updatedUser.getLastName());
        existingUser.setAge(updatedUser.getAge());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setLogin(updatedUser.getLogin());

        // Обновляем пароль только если он был изменен
        if (updatedUser.getPassword() != null && !updatedUser.getPassword().isEmpty()) {
            passwordService.encodeUserPassword(existingUser, updatedUser.getPassword());
        }

        // Обновляем роли
        existingUser.setRoles(updatedUser.getRoles());

        userRepository.save(existingUser);
    }

    @Override
    @Transactional
    public void delete(Long userId) {
        userRepository.deleteById(userId);
    }

    @Override
    public UserDetails loadUserByUsername(String identifier) throws UsernameNotFoundException {
        // Ищем пользователя по email ИЛИ login
        User user = userRepository.findByIdentifier(identifier);
        if (user == null) {
            throw new UsernameNotFoundException("User not found with identifier: " + identifier);
        }
        return user;
    }

    @Override
    public User findUserByIdentifier(String identifier) {
        return userRepository.findByIdentifier(identifier);
    }

    @Override
    public User findUserByUsername(String username) {
        // Этот метод ищет только по login (username)
        // Для поиска и по email, и по login используйте findUserByIdentifier()
        return userRepository.findByLogin(username);
    }

    // Дополнительный метод для поиска по email
    public User findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}