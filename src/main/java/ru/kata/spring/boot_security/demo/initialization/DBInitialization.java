package ru.kata.spring.boot_security.demo.initialization;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import ru.kata.spring.boot_security.demo.entity.Role;
import ru.kata.spring.boot_security.demo.entity.User;
import ru.kata.spring.boot_security.demo.service.RoleService;
import ru.kata.spring.boot_security.demo.service.UserService;

import javax.annotation.PostConstruct;
import java.util.Collections;

@Component
public class DBInitialization {
    private final UserService userService;
    private final RoleService roleService;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public DBInitialization(UserService userService, RoleService roleService,
                            PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.roleService = roleService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostConstruct
    public void init() {
        System.out.println("=== INITIALIZING DATABASE ===");

        // Создаем роли, если их нет
        if (roleService.getRoles().isEmpty()) {
            Role adminRole = new Role("ROLE_ADMIN");
            roleService.addRole(adminRole);

            Role userRole = new Role("ROLE_USER");
            roleService.addRole(userRole);

            System.out.println("Roles created: ROLE_ADMIN, ROLE_USER");
        }

        // Создаем тестового администратора, если его нет
        if (userService.findUserByIdentifier("admin@example.com") == null &&
                userService.findUserByIdentifier("admin") == null) {

            Role adminRole = roleService.findByName("ROLE_ADMIN");

            User admin = new User();
            admin.setFirstName("Admin");
            admin.setLastName("Adminov");
            admin.setAge(30);
            admin.setEmail("admin@example.com");
            admin.setLogin("admin"); // Изменили на setLogin
            admin.setPassword("admin123");
            admin.setRoles(Collections.singleton(adminRole));
            userService.save(admin);

            System.out.println("Admin user created:");
            System.out.println("  Email: admin@example.com");
            System.out.println("  Login: admin");
            System.out.println("  Password: admin123");
        }

        // Создаем тестового пользователя, если его нет
        if (userService.findUserByIdentifier("user@example.com") == null &&
                userService.findUserByIdentifier("user") == null) {

            Role userRole = roleService.findByName("ROLE_USER");

            User user = new User();
            user.setFirstName("User");
            user.setLastName("Userov");
            user.setAge(25);
            user.setEmail("user@example.com");
            user.setLogin("user"); // Изменили на setLogin
            user.setPassword("user123");
            user.setRoles(Collections.singleton(userRole));
            userService.save(user);

            System.out.println("Regular user created:");
            System.out.println("  Email: user@example.com");
            System.out.println("  Login: user");
            System.out.println("  Password: user123");
        }

        System.out.println("=== DATABASE INITIALIZATION COMPLETE ===");
    }
}