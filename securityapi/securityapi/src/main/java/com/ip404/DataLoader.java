package com.ip404;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner run(UserRepository userRepository,
                          RoleRepository roleRepository,
                          PasswordEncoder passwordEncoder) {

        return args -> {

            // -------- INSERT ROLES IF NOT EXIST --------
            if (roleRepository.findByRoleName("ADMIN").isEmpty()) {
                Role adminRole = new Role();
                adminRole.setRoleName("ADMIN");
                roleRepository.save(adminRole);
            }

            if (roleRepository.findByRoleName("USER").isEmpty()) {
                Role userRole = new Role();
                userRole.setRoleName("USER");
                roleRepository.save(userRole);
            }

            // -------- INSERT ADMIN USER --------
            if (userRepository.findByUsername("admin").isEmpty()) {

                Role adminRole = roleRepository.findByRoleName("ADMIN").get();

                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole(adminRole);

                userRepository.save(admin);
            }

            // -------- INSERT NORMAL USER --------
            if (userRepository.findByUsername("user").isEmpty()) {

                Role userRole = roleRepository.findByRoleName("USER").get();

                User user = new User();
                user.setUsername("user");
                user.setPassword(passwordEncoder.encode("user123"));
                user.setRole(userRole);

                userRepository.save(user);
            }

        };
    }
}