package com.blog.application.BlogApplication.services.impl;

import com.blog.application.BlogApplication.entities.User;
import com.blog.application.BlogApplication.exceptions.ResourceNotFoundException;
import com.blog.application.BlogApplication.payloads.UserDto;
import com.blog.application.BlogApplication.repositories.UserRepo;
import com.blog.application.BlogApplication.services.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ModelMapper modelMapper;
    @Override
    public UserDto createUser(UserDto userDto) {
            User user = this.dtoToUser(userDto);
            User savedUser = this.userRepo.save(user);
            return this.userToDto(savedUser);
    }

    @Override
    public UserDto updateUser(UserDto userDto, Integer userId) {
        User getUser = this.userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User","with user id",userId));
        getUser.setName(userDto.getName());
        getUser.setAbout(userDto.getAbout());
        getUser.setEmail(userDto.getEmail());
        getUser.setPassword(userDto.getPassword());
        User updatedUser= this.userRepo.save(getUser);
        return this.userToDto(updatedUser);
    }

    @Override
    public UserDto getUserById(Integer userId) {
        User getUser = this.userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User","with user id",userId));
        return this.userToDto(getUser);
    }

    @Override
    public List<UserDto> getAllUsers() {

        List<User> getAllUsers = this.userRepo.findAll();
        List<UserDto> userDtos =  getAllUsers.stream().map(user -> this.userToDto(user)).collect(Collectors.toList());
        return userDtos;
    }

    @Override
    public void deleteUser(Integer userId) {
        User user = this.userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User","with user id",userId));
        this.userRepo.delete(user);
    }

    public User dtoToUser(UserDto userDto){

          User user = this.modelMapper.map(userDto,User.class);
//        User user = new User();
//        user.setId(userDto.getId());
//        user.setName(userDto.getName());
//        user.setAbout(userDto.getAbout());
//        user.setEmail(userDto.getEmail());
//        user.setPassword(userDto.getPassword());
        return user;
    }

    public UserDto userToDto(User user){

          UserDto userDto = this.modelMapper.map(user, UserDto.class);
//        UserDto userDto = new UserDto();
//        userDto.setId(user.getId());
//        userDto.setAbout(user.getAbout());
//        userDto.setEmail(user.getEmail());
//        userDto.setName(user.getName());
//        userDto.setPassword(user.getPassword());
           return userDto;

    }
}
