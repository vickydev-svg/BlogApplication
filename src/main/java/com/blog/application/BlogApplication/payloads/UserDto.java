package com.blog.application.BlogApplication.payloads;


import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class UserDto {

    private int id;

    @NotEmpty
    @Size(min=4,message="username must be greater than 4 chars")
    private String name;

    @Email(message="Email address is not valid")
    private String email;

    @NotEmpty
    private String about;

    @NotEmpty
    @Size(min=3,max=10,message = "passowrd must be of 3 chars and max of 10 chars !!")
    private String password;
}
