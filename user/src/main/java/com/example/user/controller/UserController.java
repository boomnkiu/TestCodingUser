package com.example.user.controller;

import com.example.user.controller.request.CreateUserRequest;
import com.example.user.service.UserService;
import com.example.user.service.model.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.Map;

@Slf4j
@Controller
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping("/v1/users")
    public ResponseEntity getAllUser() {
        return ResponseEntity.ok(Map.of("data", getAllUser()));
    }

    @GetMapping("/v1/users/{userId}")
    public ResponseEntity getUserByUserId(@PathVariable Integer userId) {

        if (userId == null) {
            ResponseEntity.badRequest();
        }

        var user = userService.getUserById(userId);

        if (user == null) {
            ResponseEntity.notFound();
        }

        return ResponseEntity.ok(Map.of("data", user));
    }

    @PostMapping("/v1/users")
    public ResponseEntity createUser(@RequestBody CreateUserRequest request) {

        User user = userService.createUser(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/v1/users")
                .buildAndExpand("")
                .toUri();

        return ResponseEntity.created(location).body(user);
    }

    @PutMapping("/v1/users/{userId}")
    public ResponseEntity updateUser(@PathVariable Integer userId, @RequestBody CreateUserRequest request) {

        if (userId == null) {
            ResponseEntity.badRequest().body("userId must not be null");
        }

        User user = userService.getUserById(userId);

         userService.updateUser(request,user);

        return ResponseEntity.ok(Map.of("message", "update success"));
    }

    @PutMapping("/v1/users/{userId}")
    public ResponseEntity deleteUser(@PathVariable Integer userId) {

        if (userId == null) {
            ResponseEntity.badRequest().body("userId must not be null");;
        }

        User user = userService.getUserById(userId);
        if (user == null) {
            ResponseEntity.notFound();
        }

        userService.deleteUser(user);

        return ResponseEntity.ok(Map.of("message", "delete success"));
    }
}
