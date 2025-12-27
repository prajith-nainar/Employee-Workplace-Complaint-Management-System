package com.examly.springapp.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    private static List<Map<String, Object>> comments = new ArrayList<>();
    private static int idCounter = 1;

    @PostMapping
    public ResponseEntity<Map<String, Object>> addComment(
            @RequestBody Map<String, Object> comment) {

        comment.put("id", idCounter++);
        comments.add(comment);
        return new ResponseEntity<>(comment, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getAllComments() {
        return ResponseEntity.ok(comments);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getCommentById(
            @PathVariable int id) {

        for (Map<String, Object> comment : comments) {
            if (((Integer) comment.get("id")) == id) {
                return ResponseEntity.ok(comment);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateComment(
            @PathVariable int id,
            @RequestBody Map<String, Object> updatedComment) {

        for (Map<String, Object> comment : comments) {
            if (((Integer) comment.get("id")) == id) {
                comment.putAll(updatedComment);
                comment.put("id", id);
                return ResponseEntity.ok(comment);
            }
        }
        return ResponseEntity.notFound().build();
    }
}
