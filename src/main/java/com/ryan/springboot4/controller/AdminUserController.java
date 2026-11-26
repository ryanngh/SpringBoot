package com.ryan.springboot4.controller;

import com.ryan.springboot4.dto.UserForm;
import com.ryan.springboot4.entity.Role;
import com.ryan.springboot4.entity.User;
import com.ryan.springboot4.service.UserService;
import jakarta.validation.Valid;
import java.security.Principal;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/users")
public class AdminUserController {

    private final UserService userService;

    public AdminUserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String list(@RequestParam(defaultValue = "") String keyword,
                       @RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "5") int size,
                       Model model) {
        Page<User> userPage = userService.search(keyword, page, size);
        model.addAttribute("userPage", userPage);
        model.addAttribute("keyword", keyword);
        model.addAttribute("size", userPage.getSize());
        return "admin/users/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        UserForm form = new UserForm();
        form.setRole(Role.USER);
        form.setEnabled(true);
        model.addAttribute("userForm", form);
        model.addAttribute("roles", Role.values());
        model.addAttribute("isEdit", false);
        return "admin/users/form";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("userForm") UserForm userForm,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("roles", Role.values());
            model.addAttribute("isEdit", false);
            return "admin/users/form";
        }
        try {
            userService.createUser(userForm);
            redirectAttributes.addFlashAttribute("successMessage", "User created successfully.");
            return "redirect:/admin/users";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("roles", Role.values());
            model.addAttribute("isEdit", false);
            return "admin/users/form";
        }
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            User user = userService.findById(id);
            UserForm form = new UserForm();
            form.setId(user.getId());
            form.setUsername(user.getUsername());
            form.setFullName(user.getFullName());
            form.setEmail(user.getEmail());
            form.setPhone(user.getPhone());
            form.setRole(user.getRole());
            form.setEnabled(user.isEnabled());

            model.addAttribute("userForm", form);
            model.addAttribute("roles", Role.values());
            model.addAttribute("isEdit", true);
            return "admin/users/form";
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
            return "redirect:/admin/users";
        }
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("userForm") UserForm userForm,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        userForm.setId(id);
        if (bindingResult.hasErrors()) {
            model.addAttribute("roles", Role.values());
            model.addAttribute("isEdit", true);
            return "admin/users/form";
        }
        try {
            userService.updateUser(id, userForm);
            redirectAttributes.addFlashAttribute("successMessage", "User updated successfully.");
            return "redirect:/admin/users";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("roles", Role.values());
            model.addAttribute("isEdit", true);
            return "admin/users/form";
        }
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, Principal principal, RedirectAttributes redirectAttributes) {
        try {
            String currentUsername = principal != null ? principal.getName() : null;
            userService.deleteUser(id, currentUsername);
            redirectAttributes.addFlashAttribute("successMessage", "User deleted successfully.");
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        }
        return "redirect:/admin/users";
    }
}
