package com.example.ecomerce.core.domain.user;

public interface UserService {
    String singup(UserRequest userRequest);
    String singin(UserRequest userRequest);
}
