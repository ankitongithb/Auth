package com.example.AuthApplication.demo.service;

import com.example.AuthApplication.demo.dto.LoginRequest;
import com.example.AuthApplication.demo.dto.RegisterRequest;
import com.example.AuthApplication.demo.entity.User;
import com.example.AuthApplication.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    User user=new User();

    public String register(RegisterRequest request){
        if(userRepository.existsByEmail(request.getEmail())){
            return "Email already existed";
        }
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        userRepository.save(user);

        return "user registered successfully";
    }

    public String login(LoginRequest request){
       User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(
                        ()-> new RuntimeException("User not found")
                );
        if(passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        )){
            return "Login Successful";
        }
        return "Invalid Credentials";
    }
}
