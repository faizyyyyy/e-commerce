package com.faiz.ecommerce_backend.service;

import com.faiz.ecommerce_backend.dto.*;
import com.faiz.ecommerce_backend.entity.User;
import com.faiz.ecommerce_backend.repository.UserRepository;
import com.faiz.ecommerce_backend.security.JwtUtil;
import org.springframework.boot.autoconfigure.neo4j.Neo4jProperties;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;


@Service
public class AuthService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder, JwtUtil jwtUtil){
        this.userRepository=userRepository;
        this.passwordEncoder=passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public ApiResponse register(RegisterRequest request){

        if(userRepository.findByemail(request.getEmail()).isPresent()){
            return new ApiResponse("Email already Registered");
        }

        User user = new User();

        user.setName(request.getName());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());



        userRepository.save(user);

        return new ApiResponse("user registered successfully");
    }

    public LoginResponse login(LoginRequest request){
        User user = userRepository.findByemail(request.getEmail()).orElse(null);


        if(user==null){
            return new LoginResponse("Invalid Credentials",null);

        }

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            return new LoginResponse("Invalid Credentials",null);
        }

        String token = jwtUtil.GenerateToken(user.getEmail());

        return new LoginResponse("Login Successful",token);
    }

    public UserResponse getCurrentUser(){
        Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
        String email=authentication.getName();

        User user=userRepository.findByemail(email).orElseThrow(()->new RuntimeException("User not found"));
        return new UserResponse(user.getId(), user.getEmail(), user.getName());
    }


    }

