package com.scms.mapper;

import com.scms.dto.StudentResponseDTO;
import com.scms.entity.Course;
import com.scms.entity.Student;
import com.scms.util.DateUtil;
import org.springframework.stereotype.Component;

/**
 * Converts between the Student entity and its DTO representations.
 */
@Component
public class StudentMapper {

    public StudentResponseDTO toResponseDTO(Student student) {
        Course course = student.getCourse();
        return StudentResponseDTO.builder()
                .id(student.getId())
                .studentId(student.getStudentId())
                .name(student.getName())
                .email(student.getEmail())
                .mobile(student.getMobile())
                .courseId(course != null ? course.getId() : null)
                .courseName(course != null ? course.getCourseName() : null)
                .address(student.getAddress())
                .gender(student.getGender())
                .dob(student.getDob())
                .age(DateUtil.calculateAge(student.getDob()))
                .createdAt(student.getCreatedAt())
                .updatedAt(student.getUpdatedAt())
                .build();
    }
}