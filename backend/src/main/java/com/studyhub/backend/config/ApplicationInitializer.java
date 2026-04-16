package com.studyhub.backend.config;

import com.studyhub.backend.entity.Role;
import com.studyhub.backend.entity.User;
import com.studyhub.backend.repository.RoleRepository;
import com.studyhub.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Creates the admin
@Component
public class ApplicationInitializer implements CommandLineRunner {
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Value("${admin.username}")
    private String adminUsername;

    @Value("${admin.password}")
    private String adminPassword;

    @Value("${admin.email}")
    private String adminEmail;

    @Override
    public void run(String... args) throws Exception {
        Optional<User> admin = userRepository.findUserByEmail(adminEmail);
        if (admin.isEmpty()) {
            List<Role> roleList = new ArrayList<>();
            Optional<Role> adminRole = roleRepository.findRoleByName("ADMIN");
            if (adminRole.isEmpty()) {
                throw new RuntimeException("Admin role not found in the database!");
            }
            roleList.add(adminRole.get());

            User initAdmin = new User();
            initAdmin.setUsername(adminUsername);
            initAdmin.setEmail(adminEmail);
            initAdmin.setPassword(passwordEncoder.encode(adminPassword));
            initAdmin.setRoles(roleList);

            userRepository.save(initAdmin);
        }
    }
}
