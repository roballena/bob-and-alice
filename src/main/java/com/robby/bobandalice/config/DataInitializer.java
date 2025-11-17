package com.robby.bobandalice.config;

import com.robby.bobandalice.model.User;
import com.robby.bobandalice.repository.UserRepository;
import com.robby.bobandalice.util.HashUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    
    private final UserRepository userRepository;
    
    @Override
    public void run(String... args) {
        // Create default admin user if not exists
        if (userRepository.findByUsername("admin").isEmpty()) {
            String hashedPassword = HashUtil.hashPassword("admin123");
            User admin = new User("admin", hashedPassword);
            userRepository.save(admin);
            System.out.println("Default admin user created:");
            System.out.println("Username: admin");
            System.out.println("Password: admin123");
        }
    }
}