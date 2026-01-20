package com.example.oms.service;

import com.example.oms.model.User;
import com.example.oms.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final PasswordEncoder passwordEncoder;
    private UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void createUser(User user){
        this.userRepository.save(user);
    }

    public void deleteUser(Long id){
        this.userRepository.deleteById(id);
    }

    @Transactional
    public void authenticate(String userName, String password){
        User user = userRepository.findUserByUserName(userName);
        if(user == null){
            throw new EntityNotFoundException("Login Failed");
        }
        if(!passwordEncoder.matches(password, user.getPassword())){

            throw new RuntimeException("Login Failed ");
        }
    }


}
