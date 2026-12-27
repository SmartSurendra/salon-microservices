package com.user_service.serviceImpl;

import com.user_service.entity.User;
import com.user_service.repository.UserRepository;
import com.user_service.serviceInterface.UserServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService implements UserServiceInterface {

    @Autowired
    private UserRepository userRepo;

    @Override
    public ResponseEntity<User> save(User user) {
        userRepo.save(user);
        return null;
    }

    @Override
    public List<User> getAllUser() {
        return userRepo.findAll();
    }

    @Override
    public Optional<User> findById(Long id) {
        return userRepo.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        userRepo.deleteById(id);
    }
}
