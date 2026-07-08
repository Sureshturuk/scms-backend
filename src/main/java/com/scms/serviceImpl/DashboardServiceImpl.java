package com.scms.serviceImpl;

import com.scms.dto.DashboardStatsDTO;
import com.scms.dto.StudentResponseDTO;
import com.scms.entity.Student;
import com.scms.mapper.StudentMapper;
import com.scms.repository.CourseRepository;
import com.scms.repository.StudentRepository;
import com.scms.service.DashboardService;
import com.scms.util.DateUtil;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DashboardServiceImpl implements DashboardService {

    private static final DateTimeFormatter MONTH_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM");

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final StudentMapper studentMapper;

    public DashboardServiceImpl(
            StudentRepository studentRepository,
            CourseRepository courseRepository,
            StudentMapper studentMapper) {

        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.studentMapper = studentMapper;
    }

    @Override
    public DashboardStatsDTO getStats() {
        List<Student> allStudents = studentRepository.findAll();

        long totalStudents = allStudents.size();
        long totalCourses = courseRepository.count();
        long maleStudents = studentRepository.countByGenderIgnoreCase("MALE");
        long femaleStudents = studentRepository.countByGenderIgnoreCase("FEMALE");

        double averageAge = allStudents.stream()
                .mapToInt(s -> DateUtil.calculateAge(s.getDob()))
                .average()
                .orElse(0.0);

        Map<String, Long> studentsByCourse = allStudents.stream()
                .collect(Collectors.groupingBy(
                        s -> s.getCourse() != null ? s.getCourse().getCourseName() : "Unassigned",
                        LinkedHashMap::new,
                        Collectors.counting()));

        Map<String, Long> studentsByGender = allStudents.stream()
                .collect(Collectors.groupingBy(
                        Student::getGender,
                        LinkedHashMap::new,
                        Collectors.counting()));

        Map<String, Long> monthlyRegistrations = allStudents.stream()
                .filter(s -> s.getCreatedAt() != null)
                .collect(Collectors.groupingBy(
                        s -> s.getCreatedAt().format(MONTH_FORMATTER),
                        LinkedHashMap::new,
                        Collectors.counting()));

        List<StudentResponseDTO> recentStudents = studentRepository
                .findAll(PageRequest.of(0, 5, Sort.by(Sort.Direction.DESC, "createdAt")))
                .stream()
                .sorted(Comparator.comparing(Student::getCreatedAt).reversed())
                .map(studentMapper::toResponseDTO)
                .collect(Collectors.toList());

        return DashboardStatsDTO.builder()
                .totalStudents(totalStudents)
                .totalCourses(totalCourses)
                .maleStudents(maleStudents)
                .femaleStudents(femaleStudents)
                .averageAge(Math.round(averageAge * 10.0) / 10.0)
                .studentsByCourse(studentsByCourse)
                .studentsByGender(studentsByGender)
                .monthlyRegistrations(monthlyRegistrations)
                .recentStudents(recentStudents)
                .build();
    }
}