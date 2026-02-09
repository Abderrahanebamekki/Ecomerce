package com.example.ecomerce.application.controller;

import com.example.ecomerce.core.domain.user.JwtService;
import com.example.ecomerce.core.domain.user.UserRequest;
import com.example.ecomerce.core.domain.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;


    @PostMapping("/signup")
    public ResponseEntity<?> register(@RequestBody UserRequest userRequest) {
        System.out.println("hi");
        String jwtToken = userService.singup(userRequest);
        return ResponseEntity.ok(jwtToken);
    }

    @PostMapping("/login")
    public ResponseEntity<?> authenticate(@RequestBody UserRequest userRequest){
        String jwtToken = userService.singin(userRequest);
        return ResponseEntity.ok(jwtToken);
    }

}