package com.example.quorabackend.services;

import com.example.quorabackend.models.User;
import com.example.quorabackend.repositories.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
public class UserService {
    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(User user){
        if(userRepository.existsByEmail(user.getEmail())){
            throw new IllegalArgumentException("Email already exists");
        }
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUser(UUID uuid){
        return userRepository.findById(uuid)
                .orElseThrow(() -> new IllegalArgumentException("Id does not exist"));
    }

    public User updateUser(UUID uuid , User updatedUser){
        User user = userRepository.findById(uuid)
                .orElseThrow(() -> new IllegalArgumentException("Id does not exist"));
        if(Objects.nonNull(updatedUser.getEmail())){
            user.setEmail(updatedUser.getEmail());
        }
        if(updatedUser.getName() != null){
            user.setName(updatedUser.getName());
        }
        if(updatedUser.getBio() != null){
            user.setBio(updatedUser.getBio());
        }
        return userRepository.save(user);
    }


}
