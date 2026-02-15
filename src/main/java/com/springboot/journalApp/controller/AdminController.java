package com.springboot.journalApp.controller;

import com.springboot.journalApp.entity.Users;
import com.springboot.journalApp.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    UserService userService;

    @GetMapping("/all-users")
    public ResponseEntity<?> getAllUsers() {
        List<Users> users = userService.getAll();
        if(users != null && !users.isEmpty()) {
            return ResponseEntity.ok(users);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/create-admin")
    public void createAdmin(@RequestBody Users user) {
        userService.saveAdmin(user);
    }
}
