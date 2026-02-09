package com.example.ecomerce.core.domain.user;

public class UserMapper {

    public static UserEntity mapToEntity(UserRequest request) {
        return UserEntity.builder()
                .email(request.getEmail())
                .password(request.getPassword())
                .fullName(request.getFullName())
                .role(request.getRole())
                .build();
    }

}
