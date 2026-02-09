package ru.kata.spring.boot_security.demo.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ru.kata.spring.boot_security.demo.entity.User;

@Service
public class PasswordServiceImpl implements PasswordService {

    private final PasswordEncoder passwordEncoder;

    // Используем @Bean из WebSecurityConfig или создаем здесь
    public PasswordServiceImpl() {
        // Можно использовать стандартный BCryptPasswordEncoder
        // Или можно инжектировать PasswordEncoder как @Autowired
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    @Override
    public String encodePassword(String rawPassword) {
        return passwordEncoder.encode(rawPassword);
    }

    @Override
    public void encodeUserPassword(User user, String rawPassword) {
        String encodedPassword = encodePassword(rawPassword);
        user.setPassword(encodedPassword);
    }

    @Override
    public boolean matches(String rawPassword, String encodedPassword) {
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }
}