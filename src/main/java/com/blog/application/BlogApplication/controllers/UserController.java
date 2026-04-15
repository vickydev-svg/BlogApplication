package com.blog.application.BlogApplication.controllers;

import com.blog.application.BlogApplication.payloads.ApiResponse;
import com.blog.application.BlogApplication.payloads.UserDto;
import com.blog.application.BlogApplication.services.UserService;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.validation.Valid;
import lombok.Getter;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {


    @Autowired
    private UserService userService;


    // POST - Create user
    @PostMapping("/")
    public ResponseEntity<UserDto> createUser(@Valid  @RequestBody UserDto userDto){
        UserDto createdUserDto = this.userService.createUser(userDto);
        return new ResponseEntity<>(createdUserDto, HttpStatus.CREATED);

    }
    //PUT -- update user
    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(@Valid @RequestBody UserDto userDto,@PathVariable Integer id){
        UserDto updateUser = this.userService.updateUser(userDto,id);
        return ResponseEntity.ok(updateUser);
    }

    // DELETE - delete user
    @DeleteMapping("/{id}")
    //(@Pathvariable("id") Integer uid)
    public ResponseEntity<ApiResponse> deleteUser(@PathVariable("id") Integer uid){
        this.userService.deleteUser(uid);
        return new ResponseEntity<ApiResponse>(new ApiResponse("user,deleted successfully",true),HttpStatus.OK);
    }
    // GET - user get

    @GetMapping("/")
    public ResponseEntity<List<UserDto>> getAllUsers(){
        List<UserDto> allUsers= this.userService.getAllUsers();
        return new ResponseEntity<>(allUsers,HttpStatus.OK);
    }

    //GET SINGLE USER
    @GetMapping("/{userId}")
    public ResponseEntity<UserDto> getSingleUser(@PathVariable Integer userId){
        return ResponseEntity.ok(this.userService.getUserById(userId));
    }

}
