package com.scms.service;

import com.scms.dto.StudentRequestDTO;
import com.scms.dto.StudentResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface StudentService {

    StudentResponseDTO create(StudentRequestDTO request);

    StudentResponseDTO update(Long id, StudentRequestDTO request);

    void delete(Long id);

    StudentResponseDTO getById(Long id);

    Page<StudentResponseDTO> getAll(Pageable pageable);

    Page<StudentResponseDTO> search(String keyword, String gender, Long courseId, Pageable pageable);
}
