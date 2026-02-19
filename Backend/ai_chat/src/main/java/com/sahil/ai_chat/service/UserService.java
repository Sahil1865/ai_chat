package com.sahil.ai_chat.service;

import com.sahil.ai_chat.dto.LoginRequest;
import com.sahil.ai_chat.dto.UserRequest;
import com.sahil.ai_chat.dto.UserResponse;
import com.sahil.ai_chat.mapper.EntityMapper;
import com.sahil.ai_chat.model.User;
import com.sahil.ai_chat.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    public UserRepository userRepository;
    @Autowired
    public PasswordEncoder passwordEncoder;


    public ResponseEntity<UserResponse> createUser(UserRequest userRequest) {

        if(userRepository.existsByEmail(userRequest.getEmail())){
            throw new RuntimeException("User already Exists");
        }

        User user = EntityMapper.toUser(userRequest);
        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));

        User saved = userRepository.save(user);

        UserResponse response=EntityMapper.toUserResponse(saved);
        return ResponseEntity.ok(response);
    }

    public ResponseEntity<?> loginUser(LoginRequest loginRequest){
        Optional<User> user= userRepository.findByEmail(loginRequest.getEmail());

        if (user.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }
        User user1= user.get();

        if (!passwordEncoder.matches(loginRequest.getPassword(), (user1.getPassword()))){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Email or Password");
        }

        return ResponseEntity.ok("Logged in successfully");
    }


}
