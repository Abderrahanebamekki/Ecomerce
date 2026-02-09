package com.example.ecomerce.core.domain.user;


import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final BCryptPasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    @Override
    public String singup(UserRequest userRequest) {
        UserEntity userEntity = UserMapper.mapToEntity(userRequest);
        userEntity.setPassword(passwordEncoder.encode(userEntity.getPassword()));
        userRepository.save(userEntity);
        HashMap<String, Object> claims = new HashMap<>();
        String role = "ROLE_" + userEntity.getRole();
        claims.put("role", List.of(role));
        return jwtService.generateToken(claims,userEntity);
    }

    @Override
    public String singin(UserRequest userRequest) {
        UserEntity userEntity = userRepository.findByEmail(userRequest.getEmail());


        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        userRequest.getEmail(),
                        userRequest.getPassword()
                )
        );

        HashMap<String, Object> claims = new HashMap<>();
        String role = "ROLE_" + userEntity.getRole();
        claims.put("role", List.of(role));
        return jwtService.generateToken(claims,userEntity);
    }
}
