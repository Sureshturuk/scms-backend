package com.scms.repository;

import com.scms.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByStudentIdIgnoreCase(String studentId);

    boolean existsByStudentIdIgnoreCase(String studentId);

    boolean existsByStudentIdIgnoreCaseAndIdNot(String studentId, Long id);

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);

    boolean existsByMobile(String mobile);

    boolean existsByMobileAndIdNot(String mobile, Long id);

    long countByGenderIgnoreCase(String gender);

    /**
     * Search across multiple fields (name, studentId, email, mobile, course name)
     * with pagination, sorting and optional gender filter all handled by the caller
     * via the Pageable + this single query.
     */
    @Query("""
            SELECT s FROM Student s
            JOIN s.course c
            WHERE (:keyword IS NULL OR :keyword = '' OR
                   LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
                   LOWER(s.studentId) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
                   LOWER(s.email) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
                   s.mobile LIKE CONCAT('%', :keyword, '%') OR
                   LOWER(c.courseName) LIKE LOWER(CONCAT('%', :keyword, '%')))
              AND (:gender IS NULL OR :gender = '' OR LOWER(s.gender) = LOWER(:gender))
              AND (:courseId IS NULL OR c.id = :courseId)
            """)
    Page<Student> search(@Param("keyword") String keyword,
                          @Param("gender") String gender,
                          @Param("courseId") Long courseId,
                          Pageable pageable);
}
