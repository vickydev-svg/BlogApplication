package com.blog.application.BlogApplication.services;

import com.blog.application.BlogApplication.payloads.UserDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {

    // create user
    UserDto createUser(UserDto user);

    //update user
    UserDto updateUser(UserDto user,Integer userId);

    UserDto getUserById(Integer userId);

    List<UserDto> getAllUsers();

    void deleteUser(Integer userId);
}
