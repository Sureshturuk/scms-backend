package com.scms.serviceImpl;

import com.scms.dto.StudentRequestDTO;
import com.scms.dto.StudentResponseDTO;
import com.scms.entity.Course;
import com.scms.entity.Student;
import com.scms.exception.DuplicateResourceException;
import com.scms.exception.ResourceNotFoundException;
import com.scms.mapper.StudentMapper;
import com.scms.repository.CourseRepository;
import com.scms.repository.StudentRepository;
import com.scms.service.StudentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentServiceImpl implements StudentService {

    private static final Logger log = LoggerFactory.getLogger(StudentServiceImpl.class);

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final StudentMapper studentMapper;

    public StudentServiceImpl(
            StudentRepository studentRepository,
            CourseRepository courseRepository,
            StudentMapper studentMapper) {

        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.studentMapper = studentMapper;
    }

    @Override
    @Transactional
    public StudentResponseDTO create(StudentRequestDTO request) {
        validateNoDuplicates(request, null);

        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course", "id", request.getCourseId()));

        Student student = Student.builder()
                .studentId(request.getStudentId().toUpperCase())
                .name(request.getName())
                .email(request.getEmail().toLowerCase())
                .mobile(request.getMobile())
                .course(course)
                .address(request.getAddress())
                .gender(request.getGender().toUpperCase())
                .dob(request.getDob())
                .build();

        Student saved = studentRepository.save(student);
        log.info("Created student '{}' ({})", saved.getName(), saved.getStudentId());
        return studentMapper.toResponseDTO(saved);
    }

    @Override
    @Transactional
    public StudentResponseDTO update(Long id, StudentRequestDTO request) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", "id", id));

        validateNoDuplicates(request, id);

        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course", "id", request.getCourseId()));

        student.setStudentId(request.getStudentId().toUpperCase());
        student.setName(request.getName());
        student.setEmail(request.getEmail().toLowerCase());
        student.setMobile(request.getMobile());
        student.setCourse(course);
        student.setAddress(request.getAddress());
        student.setGender(request.getGender().toUpperCase());
        student.setDob(request.getDob());

        Student updated = studentRepository.save(student);
        log.info("Updated student id={}", id);
        return studentMapper.toResponseDTO(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", "id", id));
        studentRepository.delete(student);
        log.info("Deleted student id={}", id);
    }

    /**
     * readOnly=true keeps the Hibernate session open for the duration of this method.
     * Required because spring.jpa.open-in-view=false closes the session as soon as the
     * repository call returns — without this, studentMapper.toResponseDTO() touching the
     * lazy Student.course association throws LazyInitializationException (HTTP 500).
     */
    @Override
    @Transactional(readOnly = true)
    public StudentResponseDTO getById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", "id", id));
        return studentMapper.toResponseDTO(student);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<StudentResponseDTO> getAll(Pageable pageable) {
        return studentRepository.findAll(pageable).map(studentMapper::toResponseDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<StudentResponseDTO> search(String keyword, String gender, Long courseId, Pageable pageable) {
        return studentRepository.search(keyword, gender, courseId, pageable).map(studentMapper::toResponseDTO);
    }

    /**
     * Enforces uniqueness on Student ID, email and mobile. When {@code excludeId}
     * is non-null (update flow) the student's own record is excluded from the check.
     */
    private void validateNoDuplicates(StudentRequestDTO request, Long excludeId) {
        boolean studentIdTaken = excludeId == null
                ? studentRepository.existsByStudentIdIgnoreCase(request.getStudentId())
                : studentRepository.existsByStudentIdIgnoreCaseAndIdNot(request.getStudentId(), excludeId);
        if (studentIdTaken) {
            throw new DuplicateResourceException("Student", "studentId", request.getStudentId());
        }

        boolean emailTaken = excludeId == null
                ? studentRepository.existsByEmailIgnoreCase(request.getEmail())
                : studentRepository.existsByEmailIgnoreCaseAndIdNot(request.getEmail(), excludeId);
        if (emailTaken) {
            throw new DuplicateResourceException("Student", "email", request.getEmail());
        }

        boolean mobileTaken = excludeId == null
                ? studentRepository.existsByMobile(request.getMobile())
                : studentRepository.existsByMobileAndIdNot(request.getMobile(), excludeId);
        if (mobileTaken) {
            throw new DuplicateResourceException("Student", "mobile", request.getMobile());
        }
    }
}
