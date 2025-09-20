package com.example.quorabackend.controllers;

import com.example.quorabackend.models.User;
import com.example.quorabackend.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/user")

public class UserController {
    UserService userService;
     public UserController(UserService userService) {
        this.userService = userService;
     }

     @PostMapping
     public ResponseEntity<User> createUser(@RequestBody User user){
             User result = userService.createUser(user);
             return new ResponseEntity<>(result, HttpStatus.CREATED);
     }

     @GetMapping
     public ResponseEntity<List<User>> getAllUsers(){
         List<User> result = userService.getAllUsers();
         return new ResponseEntity<>(result , HttpStatus.OK);
     }

     @GetMapping("/{id}")

     public ResponseEntity<User> getUserById(@PathVariable UUID id){
         User result = userService.getUser(id);
         return new ResponseEntity<>(result, HttpStatus.OK);
     }


    @PutMapping("/{id}")

    public ResponseEntity<User> updateUser(@PathVariable UUID id, @RequestBody User user){
         User result = userService.updateUser(id, user);
         return new ResponseEntity<>(result, HttpStatus.OK);
    }

}
