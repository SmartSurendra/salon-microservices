package com.user_service.serviceInterface;

import com.user_service.entity.User;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

public interface UserServiceInterface {

    ResponseEntity<User> save(User user);
    List<User> getAllUser();
    Optional<User> findById(Long id);
    void deleteById(Long id);
}
