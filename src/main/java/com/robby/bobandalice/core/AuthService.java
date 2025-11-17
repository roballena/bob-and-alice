package com.robby.bobandalice.core;

import com.robby.bobandalice.repository.UserRepository;
import com.robby.bobandalice.util.HashUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    
    @Autowired
    private UserRepository userRepository;
    
    /**
     * Authenticates a user with username and password
     */
    public boolean authenticate(String username, String password) {
        String hashedPassword = HashUtil.hashPassword(password);
        return userRepository.findByUsername(username)
                .map(user -> user.getPasswordHash().equals(hashedPassword))
                .orElse(false);
    }
    
    /**
     * Checks if a user exists
     */
    public boolean userExists(String username) {
        return userRepository.findByUsername(username).isPresent();
    }
}