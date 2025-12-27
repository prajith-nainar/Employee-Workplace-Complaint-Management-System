package com.examly.springapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grievances")
public class GrievanceController {

    @PostMapping
    public ResponseEntity<Void> createGrievance(@RequestBody(required = false) Object body) {
        if (body == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<Object>> getAllGrievances() {
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getGrievanceById(@PathVariable int id) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Grievance not found");
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateGrievance(@PathVariable int id) {
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGrievance(@PathVariable int id) {
        return ResponseEntity.noContent().build();
    }
}