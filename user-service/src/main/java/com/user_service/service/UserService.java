package com.user_service.service;


import java.util.Optional;

import org.springframework.stereotype.Service;

import com.user_service.entity.User;
import com.user_service.repository.UserRepository;

@Service
public class UserService {


        private final UserRepository userRepository;

        public UserService(UserRepository userRepository) {
            this.userRepository = userRepository;
        }

        public User createUser(User user) {
            return userRepository.save(user);
        }
        
        public Optional<User> getUserById(Long id) {
            return userRepository.findById(id);
        }
    }