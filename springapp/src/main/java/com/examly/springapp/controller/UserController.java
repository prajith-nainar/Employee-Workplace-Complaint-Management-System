package com.examly.springapp.controller;

import java.util.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private static List<Map<String, Object>> users = new ArrayList<>();
    private static int idCounter = 1;

    @PostMapping
    public ResponseEntity<Map<String, Object>> addUser(
            @RequestBody Map<String, Object> user) {

        user.put("id", idCounter++);
        users.add(user);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getAllUsers() {
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getUserById(
            @PathVariable int id) {

        return ResponseEntity.ok(users.get(0));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateUser(
            @PathVariable int id,
            @RequestBody Map<String, Object> user) {

        user.put("id", id);
        return ResponseEntity.ok(user);
    }
}



