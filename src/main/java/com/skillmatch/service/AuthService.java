package com.skillmatch.service;

import com.skillmatch.domain.User;
import com.skillmatch.domain.UserFactory;
import com.skillmatch.repository.UserRepository;
import com.skillmatch.repository.UserRepositoryImpl;
import org.mindrot.jbcrypt.BCrypt;

public class AuthService {
    
    private UserRepository userRepository;

    public AuthService() {
        this.userRepository = new UserRepositoryImpl();
    }

    public boolean register(String email, String name, String password, String roleStr) {
        if (userRepository.findByEmail(email) != null) {
            return false; // User already exists
        }
        
        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
        User newUser = UserFactory.createUser(email, name, hashedPassword, roleStr);
        
        userRepository.save(newUser);
        return true;
    }

    public User validateCredentials(String email, String password) {
        User user = userRepository.findByEmail(email);
        if (user != null && BCrypt.checkpw(password, user.getPassword())) {
            return user;
        }
        return null;
    }
}
