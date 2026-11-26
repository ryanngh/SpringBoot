package com.ryan.springboot4.config;

import com.ryan.springboot4.entity.Category;
import com.ryan.springboot4.entity.Role;
import com.ryan.springboot4.entity.User;
import com.ryan.springboot4.repository.CategoryRepository;
import com.ryan.springboot4.repository.UserRepository;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(UserRepository userRepository,
                      CategoryRepository categoryRepository,
                      PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        seedUsers();
        seedCategories();
    }

    private void seedUsers() {
        if (userRepository.count() > 0) {
            return;
        }

        User admin = buildUser("admin", "admin123", "System Administrator", "admin@springboot4.local", "0901000001", Role.ADMIN, true);
        User user1 = buildUser("user", "user123", "Regular User", "user@springboot4.local", "0901000002", Role.USER, true);
        User user2 = buildUser("nguyenvana", "123456", "Nguyen Van A", "vana@springboot4.local", "0901000003", Role.USER, true);
        User user3 = buildUser("tranthib", "123456", "Tran Thi B", "thib@springboot4.local", "0901000004", Role.USER, true);
        User user4 = buildUser("levanc", "123456", "Le Van C", "vanc@springboot4.local", "0901000005", Role.USER, true);
        User user5 = buildUser("phamthid", "123456", "Pham Thi D", "thid@springboot4.local", "0901000006", Role.USER, false);
        User user6 = buildUser("hoangvane", "123456", "Hoang Van E", "vane@springboot4.local", "0901000007", Role.USER, true);
        User user7 = buildUser("vuthif", "123456", "Vu Thi F", "thif@springboot4.local", "0901000008", Role.ADMIN, true);

        userRepository.saveAll(List.of(admin, user1, user2, user3, user4, user5, user6, user7));
    }

    private User buildUser(String username, String rawPassword, String fullName,
                           String email, String phone, Role role, boolean enabled) {
        User u = new User();
        u.setUsername(username);
        u.setPassword(passwordEncoder.encode(rawPassword));
        u.setFullName(fullName);
        u.setEmail(email);
        u.setPhone(phone);
        u.setRole(role);
        u.setEnabled(enabled);
        return u;
    }

    private void seedCategories() {
        if (categoryRepository.count() > 0) {
            return;
        }

        List<Category> categories = List.of(
            buildCategory("Electronics", "Smartphones, laptops, tablets, and accessories", true),
            buildCategory("Books", "Programming, fiction, science, and textbooks", true),
            buildCategory("Fashion", "Men and women clothing, shoes, and bags", true),
            buildCategory("Home & Kitchen", "Appliances, cookware, and home decor", true),
            buildCategory("Sports & Outdoors", "Fitness gear, camping, and cycling equipment", true),
            buildCategory("Beauty & Health", "Skincare, personal care, and supplements", true),
            buildCategory("Toys & Games", "Board games, puzzles, and educational toys", true),
            buildCategory("Automotive", "Car accessories, maintenance tools, and parts", false),
            buildCategory("Music & Instruments", "Guitars, keyboards, and studio audio", true),
            buildCategory("Office Supplies", "Stationery, ergonomic chairs, and desks", true),
            buildCategory("Pet Supplies", "Food, toys, and grooming products for pets", true),
            buildCategory("Groceries", "Organic food, beverages, and pantry staples", true)
        );
        categoryRepository.saveAll(categories);
    }

    private Category buildCategory(String name, String description, boolean active) {
        Category c = new Category();
        c.setName(name);
        c.setDescription(description);
        c.setActive(active);
        return c;
    }
}
