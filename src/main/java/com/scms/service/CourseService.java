package com.scms.service;

import com.scms.dto.CourseRequestDTO;
import com.scms.dto.CourseResponseDTO;

import java.util.List;

public interface CourseService {

    CourseResponseDTO create(CourseRequestDTO request);

    CourseResponseDTO update(Long id, CourseRequestDTO request);

    void delete(Long id);

    CourseResponseDTO getById(Long id);

    List<CourseResponseDTO> getAll();
}
