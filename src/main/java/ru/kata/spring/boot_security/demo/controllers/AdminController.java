package ru.kata.spring.boot_security.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.kata.spring.boot_security.demo.entity.User;
import ru.kata.spring.boot_security.demo.service.RoleService;
import ru.kata.spring.boot_security.demo.service.UserService;

import javax.validation.Valid;
import java.security.Principal;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;
    private final RoleService roleService;

    public AdminController(UserService userService, RoleService roleService) {
        this.userService = userService;
        this.roleService = roleService;
    }

    @GetMapping
    public String showUserList(
            @RequestParam(value = "editUserId", required = false) Long editUserId,
            Model model, Principal principal) {

        // Используем findUserByIdentifier() вместо findUserByUsername()
        User authUser = userService.findUserByIdentifier(principal.getName());
        model.addAttribute("authUser", authUser);
        model.addAttribute("users", userService.findAll());
        model.addAttribute("allRoles", roleService.getRoles());

        if (editUserId != null) {
            User editUser = userService.findById(editUserId);
            model.addAttribute("editUser", editUser);
        } else {
            model.addAttribute("editUser", new User());
        }

        return "admin";
    }

    @GetMapping("/new")
    public String createUser(Model model, Principal principal) {
        User authUser = userService.findUserByIdentifier(principal.getName());
        model.addAttribute("authUser", authUser);
        model.addAttribute("user", new User());
        model.addAttribute("allRoles", roleService.getRoles());
        return "new";
    }

    @PostMapping("/new")
    public String createUser(@ModelAttribute("user") @Valid User user,
                             BindingResult result,
                             Model model,
                             Principal principal) {
        if (result.hasErrors()) {
            User authUser = userService.findUserByIdentifier(principal.getName());
            model.addAttribute("authUser", authUser);
            model.addAttribute("allRoles", roleService.getRoles());
            return "new";
        }
        userService.save(user);
        return "redirect:/admin";
    }

    @PostMapping("/edit")
    public String editUser(@ModelAttribute("editUser") @Valid User user,
                           BindingResult result,
                           Model model,
                           Principal principal) {
        if (result.hasErrors()) {
            User authUser = userService.findUserByIdentifier(principal.getName());
            model.addAttribute("authUser", authUser);
            model.addAttribute("users", userService.findAll());
            model.addAttribute("allRoles", roleService.getRoles());
            return "admin";
        }
        userService.update(user);
        return "redirect:/admin";
    }

    @PostMapping("/delete/{id}")
    public String deleteUser(@PathVariable("id") Long id) {
        userService.delete(id);
        return "redirect:/admin";
    }
}