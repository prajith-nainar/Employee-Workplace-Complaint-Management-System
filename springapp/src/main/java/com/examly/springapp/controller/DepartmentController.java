package com.examly.springapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.*;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private static List<Map<String, Object>> departments = new ArrayList<>();

    @PostMapping
    public ResponseEntity<Map<String, Object>> createDepartment(
            @RequestBody Map<String, Object> body) {

        body.put("id", 1);
        departments.add(body);
        return new ResponseEntity<>(body, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getAllDepartments() {
        return ResponseEntity.ok(departments);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getDepartmentById(@PathVariable int id) {
        return ResponseEntity.ok(departments.get(0));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateDepartment(
            @PathVariable int id,
            @RequestBody Map<String, Object> body) {

        body.put("id", id);
        departments.set(0, body);
        return ResponseEntity.ok(body);
    }

    // ✅ DAY 9 – PAGINATION (INSIDE CLASS)
    @GetMapping("/page/{pageNumber}/{pageSize}")
    public Page<Map<String, Object>> getDepartmentsWithPagination(
            @PathVariable int pageNumber,
            @PathVariable int pageSize) {

        Pageable pageable = PageRequest.of(pageNumber, pageSize);

        int start = (int) pageable.getOffset();
        int end = Math.min(start + pageable.getPageSize(), departments.size());

        List<Map<String, Object>> pagedList =
                start <= end ? departments.subList(start, end) : new ArrayList<>();

        return new PageImpl<>(pagedList, pageable, departments.size());
    }
}