package com.scms.controller;

import com.scms.dto.ApiResponseDTO;
import com.scms.dto.CourseRequestDTO;
import com.scms.dto.CourseResponseDTO;
import com.scms.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public ResponseEntity<ApiResponseDTO<CourseResponseDTO>> create(
            @Valid @RequestBody CourseRequestDTO request) {

        CourseResponseDTO created = courseService.create(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDTO.success("Course created successfully", created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<CourseResponseDTO>> update(
            @PathVariable Long id,
            @Valid @RequestBody CourseRequestDTO request) {

        CourseResponseDTO updated = courseService.update(id, request);

        return ResponseEntity.ok(
                ApiResponseDTO.success("Course updated successfully", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<Void>> delete(@PathVariable Long id) {

        courseService.delete(id);

        return ResponseEntity.ok(
                ApiResponseDTO.success("Course deleted successfully", null));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<CourseResponseDTO>> getById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                ApiResponseDTO.success("Course fetched successfully",
                        courseService.getById(id)));
    }

    @GetMapping
    public ResponseEntity<ApiResponseDTO<List<CourseResponseDTO>>> getAll() {

        return ResponseEntity.ok(
                ApiResponseDTO.success("Courses fetched successfully",
                        courseService.getAll()));
    }
}