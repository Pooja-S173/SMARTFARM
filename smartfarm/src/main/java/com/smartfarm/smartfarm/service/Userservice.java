package com.smartfarm.smartfarm.service;

//package com.smartfarm.smartfarm.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.smartfarm.smartfarm.repository.UserRepository;
import com.smartfarm.smartfarm.entity.User;
import java.util.List;

@Service
public class Userservice {

    @Autowired
    private UserRepository userRepository;

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
