package com.blog.application.BlogApplication.repositories;

import com.blog.application.BlogApplication.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Integer> {


}
