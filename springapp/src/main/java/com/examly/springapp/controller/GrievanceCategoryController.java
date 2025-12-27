package com.examly.springapp.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/grievance-categories")
public class GrievanceCategoryController {

    private static List<Map<String, Object>> categories = new ArrayList<>();
    private static int idCounter = 1;

    @PostMapping
    public ResponseEntity<Map<String, Object>> addCategory(
            @RequestBody Map<String, Object> category) {

        category.put("id", idCounter++);
        categories.add(category);
        return new ResponseEntity<>(category, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getAllCategories() {
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getCategoryById(@PathVariable int id) {
        for (Map<String, Object> cat : categories) {
            if (((Integer) cat.get("id")) == id) {
                return ResponseEntity.ok(cat);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateCategory(
            @PathVariable int id,
            @RequestBody Map<String, Object> updatedCategory) {

        for (Map<String, Object> cat : categories) {
            if (((Integer) cat.get("id")) == id) {
                cat.putAll(updatedCategory);
                cat.put("id", id);
                return ResponseEntity.ok(cat);
            }
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/search/{query}")
    public ResponseEntity<List<Map<String, Object>>> searchCategories(
            @PathVariable String query) {

        String q = query.toLowerCase();

        List<Map<String, Object>> result = categories.stream()
                .filter(cat -> {
                    Object name = cat.get("name");
                    Object categoryName = cat.get("categoryName");

                    return (name != null && name.toString().toLowerCase().contains(q)) ||
                           (categoryName != null && categoryName.toString().toLowerCase().contains(q));
                })
                .collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }
}

