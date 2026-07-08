package com.scms.serviceImpl;

import com.scms.dto.CourseRequestDTO;
import com.scms.dto.CourseResponseDTO;
import com.scms.entity.Course;
import com.scms.exception.DuplicateResourceException;
import com.scms.exception.ResourceNotFoundException;
import com.scms.mapper.CourseMapper;
import com.scms.repository.CourseRepository;
import com.scms.service.CourseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseServiceImpl implements CourseService {

    private static final Logger log = LoggerFactory.getLogger(CourseServiceImpl.class);

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    public CourseServiceImpl(CourseRepository courseRepository, CourseMapper courseMapper) {
        this.courseRepository = courseRepository;
        this.courseMapper = courseMapper;
    }

    @Override
    @Transactional
    public CourseResponseDTO create(CourseRequestDTO request) {
        if (courseRepository.existsByCourseCodeIgnoreCase(request.getCourseCode())) {
            throw new DuplicateResourceException("Course", "courseCode", request.getCourseCode());
        }
        Course course = Course.builder()
                .courseName(request.getCourseName())
                .courseCode(request.getCourseCode().toUpperCase())
                .duration(request.getDuration())
                .fee(request.getFee())
                .description(request.getDescription())
                .build();
        Course saved = courseRepository.save(course);
        log.info("Created course '{}' ({})", saved.getCourseName(), saved.getCourseCode());
        return courseMapper.toResponseDTO(saved);
    }

    @Override
    @Transactional
    public CourseResponseDTO update(Long id, CourseRequestDTO request) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course", "id", id));
        if (courseRepository.existsByCourseCodeIgnoreCaseAndIdNot(request.getCourseCode(), id)) {
            throw new DuplicateResourceException("Course", "courseCode", request.getCourseCode());
        }
        course.setCourseName(request.getCourseName());
        course.setCourseCode(request.getCourseCode().toUpperCase());
        course.setDuration(request.getDuration());
        course.setFee(request.getFee());
        course.setDescription(request.getDescription());
        Course updated = courseRepository.save(course);
        log.info("Updated course id={}", id);
        return courseMapper.toResponseDTO(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course", "id", id));
        if (!course.getStudents().isEmpty()) {
            throw new DuplicateResourceException(
                    "Cannot delete course '" + course.getCourseName() + "' - it has enrolled students");
        }
        courseRepository.delete(course);
        log.info("Deleted course id={}", id);
    }

    /**
     * readOnly=true keeps the Hibernate session open for the duration of this method.
     * Required because spring.jpa.open-in-view=false closes the session as soon as the
     * repository call returns — without this, courseMapper.toResponseDTO() touching the
     * lazy Course.students collection (to compute enrolledStudents) throws
     * LazyInitializationException (HTTP 500).
     */
    @Override
    @Transactional(readOnly = true)
    public CourseResponseDTO getById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course", "id", id));
        return courseMapper.toResponseDTO(course);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseResponseDTO> getAll() {
        return courseRepository.findAll().stream()
                .map(courseMapper::toResponseDTO)
                .collect(Collectors.toList());
    }
}
