package com.ryan.springboot4;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.logout;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.forwardedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.ryan.springboot4.repository.CategoryRepository;
import com.ryan.springboot4.repository.UserRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest
class SpringBoot4ApplicationTests {

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    private MockMvc mockMvc;

    @BeforeEach
    void setup() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(context)
                .apply(springSecurity())
                .build();
    }

    @Test
    void contextLoadsAndSeedsData() {
        Assertions.assertTrue(userRepository.existsByUsername("admin"));
        Assertions.assertTrue(userRepository.existsByUsername("user"));
        Assertions.assertTrue(categoryRepository.count() >= 12);
    }

    @Test
    void registerLoginAndLogoutFlowWorks() throws Exception {
        mockMvc.perform(post("/register")
                        .with(csrf())
                        .param("username", "newuser01")
                        .param("fullName", "New Test User")
                        .param("email", "newuser01@example.com")
                        .param("phone", "0909999888")
                        .param("password", "secret123")
                        .param("confirmPassword", "secret123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?registered=true"));

        Assertions.assertTrue(userRepository.existsByUsername("newuser01"));

        mockMvc.perform(formLogin("/login").user("newuser01").password("secret123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        mockMvc.perform(logout("/logout"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?logout=true"));
    }

    @Test
    void regularUserCannotAccessAdminEndpoints() throws Exception {
        mockMvc.perform(get("/admin/categories").with(user("user").roles("USER")))
                .andExpect(status().isForbidden())
                .andExpect(forwardedUrl("/access-denied"));

        mockMvc.perform(get("/admin/users").with(user("user").roles("USER")))
                .andExpect(status().isForbidden())
                .andExpect(forwardedUrl("/access-denied"));
    }

    @Test
    void adminCategoryCrudSearchAndPaginationWork() throws Exception {
        mockMvc.perform(get("/admin/categories")
                        .param("keyword", "Elec")
                        .param("page", "0")
                        .param("size", "5")
                        .with(user("admin").roles("ADMIN")))
                .andExpect(status().isOk())
                .andExpect(forwardedUrl("/WEB-INF/views/admin/categories/list.jsp"))
                .andExpect(model().attributeExists("categoryPage"));

        mockMvc.perform(post("/admin/categories/create")
                        .with(user("admin").roles("ADMIN"))
                        .with(csrf())
                        .param("name", "Gaming Gear")
                        .param("description", "Keyboards and mice")
                        .param("active", "true"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin/categories"));

        Long createdId = categoryRepository.findAll().stream()
                .filter(c -> "Gaming Gear".equals(c.getName()))
                .findFirst()
                .orElseThrow()
                .getId();

        mockMvc.perform(post("/admin/categories/edit/" + createdId)
                        .with(user("admin").roles("ADMIN"))
                        .with(csrf())
                        .param("name", "Gaming Gear Pro")
                        .param("description", "Updated description")
                        .param("active", "false"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin/categories"));

        Assertions.assertEquals("Gaming Gear Pro",
                categoryRepository.findById(createdId).orElseThrow().getName());

        mockMvc.perform(post("/admin/categories/delete/" + createdId)
                        .with(user("admin").roles("ADMIN"))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin/categories"));

        Assertions.assertFalse(categoryRepository.existsById(createdId));
    }

    @Test
    void adminUserCrudSearchAndPaginationWork() throws Exception {
        mockMvc.perform(get("/admin/users")
                        .param("keyword", "Nguyen")
                        .param("page", "0")
                        .param("size", "5")
                        .with(user("admin").roles("ADMIN")))
                .andExpect(status().isOk())
                .andExpect(forwardedUrl("/WEB-INF/views/admin/users/list.jsp"))
                .andExpect(model().attributeExists("userPage"));

        mockMvc.perform(post("/admin/users/create")
                        .with(user("admin").roles("ADMIN"))
                        .with(csrf())
                        .param("username", "cruduser01")
                        .param("fullName", "CRUD User")
                        .param("email", "cruduser01@example.com")
                        .param("phone", "0912345678")
                        .param("password", "pass1234")
                        .param("role", "USER")
                        .param("enabled", "true"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin/users"));

        Long createdId = userRepository.findByUsername("cruduser01").orElseThrow().getId();

        mockMvc.perform(post("/admin/users/edit/" + createdId)
                        .with(user("admin").roles("ADMIN"))
                        .with(csrf())
                        .param("username", "cruduser01")
                        .param("fullName", "CRUD User Updated")
                        .param("email", "cruduser01@example.com")
                        .param("phone", "0912345679")
                        .param("password", "")
                        .param("role", "ADMIN")
                        .param("enabled", "true"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin/users"));

        Assertions.assertEquals("CRUD User Updated",
                userRepository.findById(createdId).orElseThrow().getFullName());

        mockMvc.perform(post("/admin/users/delete/" + createdId)
                        .with(user("admin").roles("ADMIN"))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin/users"));

        Assertions.assertFalse(userRepository.existsById(createdId));
    }
}
