package com.ex.springboot_backend.user.service;



import com.ex.springboot_backend.user.dto.UserDto;
import com.ex.springboot_backend.user.model.User;

import java.util.List;

public interface UserService {
    void saveUser(UserDto userDto);

    User findUserByEmail(String email);
}