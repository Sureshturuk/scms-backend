package com.scms.controller;

import com.scms.dto.ApiResponseDTO;
import com.scms.dto.StudentRequestDTO;
import com.scms.dto.StudentResponseDTO;
import com.scms.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    // Manual constructor injection
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<ApiResponseDTO<StudentResponseDTO>> create(
            @Valid @RequestBody StudentRequestDTO request) {

        StudentResponseDTO created = studentService.create(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDTO.success("Student created successfully", created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<StudentResponseDTO>> update(
            @PathVariable Long id,
            @Valid @RequestBody StudentRequestDTO request) {

        StudentResponseDTO updated = studentService.update(id, request);

        return ResponseEntity.ok(
                ApiResponseDTO.success("Student updated successfully", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<Void>> delete(@PathVariable Long id) {

        studentService.delete(id);

        return ResponseEntity.ok(
                ApiResponseDTO.success("Student deleted successfully", null));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<StudentResponseDTO>> getById(
            @PathVariable Long id) {

        StudentResponseDTO student = studentService.getById(id);

        return ResponseEntity.ok(
                ApiResponseDTO.success("Student fetched successfully", student));
    }

    /**
     * Returns a paginated, sortable list of students.
     * Example:
     * GET /students?page=0&size=10&sortBy=name&direction=asc
     */
    @GetMapping
    public ResponseEntity<ApiResponseDTO<Page<StudentResponseDTO>>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {

        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<StudentResponseDTO> result = studentService.getAll(pageable);

        return ResponseEntity.ok(
                ApiResponseDTO.success("Students fetched successfully", result));
    }

    /**
     * Search students by keyword.
     * Example:
     * GET /students/search/John?gender=MALE&courseId=1&page=0&size=10
     */
    @GetMapping("/search/{name}")
    public ResponseEntity<ApiResponseDTO<Page<StudentResponseDTO>>> search(
            @PathVariable("name") String keyword,
            @RequestParam(required = false) String gender,
            @RequestParam(required = false) Long courseId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {

        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<StudentResponseDTO> result =
                studentService.search(keyword, gender, courseId, pageable);

        return ResponseEntity.ok(
                ApiResponseDTO.success("Search results fetched successfully", result));
    }
}