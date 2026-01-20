package com.example.oms.security;

import com.example.oms.model.User;
import com.example.oms.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String userName){
        User user = userRepository.findByUserName(userName).orElseThrow(() -> new UsernameNotFoundException("User Not Found"));
        return new CustomUserDetails(user);
    }

}
