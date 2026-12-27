package com.user_service.controller;

import com.user_service.Exception.UserException;
import com.user_service.entity.User;
import com.user_service.serviceInterface.UserServiceInterface;
import jakarta.validation.Valid;
import org.apache.logging.log4j.message.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserServiceInterface userInterface;

    @PostMapping("/user")
    public ResponseEntity<?> createUser(@RequestBody @Valid User user){
        userInterface.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body("user created");
    }

    // get all user
    @GetMapping("/allUsers")
    public ResponseEntity<List<User>> getUser(){
        List<User> users=userInterface.getAllUser();
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    // get one user based on id
    @GetMapping("/user/{id}")
    public User getUserById(@PathVariable Long id) throws Exception {
        System.err.println("in one user find controller");
        Optional<User> oneUser= userInterface.findById(id);

        if(oneUser.isPresent()){
            return oneUser.get();
        }
        throw new UserException("user not found :"+id);
    }

    @PutMapping("/update/{id}")
    public User updateUser(@RequestBody User user, @PathVariable Long id){
        Optional<User> oneUser= userInterface.findById(id);
        User existingUser=oneUser.get();

        existingUser.setFullname(user.getFullname());
        existingUser.setEmil(user.getEmil());
        existingUser.setRole(user.getRole());
        existingUser.setCreated_at(user.getCreated_at());
        existingUser.setUpdated_at(user.getUpdated_at());
        User updatedUser= userInterface.save(existingUser).getBody();

        return updatedUser;
    }

    @DeleteMapping("/delete/{id}")
    public  ResponseEntity<?> deleteUserById(@PathVariable Long id) throws UserException {

        Optional<User> oneUser= userInterface.findById(id);
        if(oneUser.isEmpty()){
            throw new UserException("user not exist:"+id);
        }
        userInterface.deleteById(oneUser.get().getId());
        return ResponseEntity.ok("user deleted");
    }
}
