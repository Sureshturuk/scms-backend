package com.scms.mapper;

import com.scms.dto.CourseResponseDTO;
import com.scms.entity.Course;
import org.springframework.stereotype.Component;

/**
 * Converts between the Course entity and its DTO representations.
 */
@Component
public class CourseMapper {

    public CourseResponseDTO toResponseDTO(Course course) {
        return CourseResponseDTO.builder()
                .id(course.getId())
                .courseName(course.getCourseName())
                .courseCode(course.getCourseCode())
                .duration(course.getDuration())
                .fee(course.getFee())
                .description(course.getDescription())
                .enrolledStudents(course.getStudents() != null ? course.getStudents().size() : 0)
                .build();
    }
}
