package com.studentdemo.repository;

import com.studentdemo.domain.entity.Student;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface StudentRepository extends JpaRepository<Student, Long> {

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);

    boolean existsByStudentCodeIgnoreCase(String studentCode);

    boolean existsByStudentCodeIgnoreCaseAndIdNot(String studentCode, Long id);

    Optional<Student> findByStudentCodeIgnoreCase(String studentCode);

    @Query("""
            SELECT DISTINCT s FROM Student s
            LEFT JOIN FETCH s.subjectMarks
            WHERE s.id = :id
            """)
    Optional<Student> findByIdWithMarks(@Param("id") Long id);

    @Query(
            value = """
                    SELECT s FROM Student s
                    WHERE (:query IS NULL OR :query = ''
                        OR LOWER(s.firstName) LIKE LOWER(CONCAT('%', :query, '%'))
                        OR LOWER(s.lastName) LIKE LOWER(CONCAT('%', :query, '%'))
                        OR LOWER(s.email) LIKE LOWER(CONCAT('%', :query, '%'))
                        OR LOWER(s.studentCode) LIKE LOWER(CONCAT('%', :query, '%')))
                    """,
            countQuery = """
                    SELECT COUNT(s) FROM Student s
                    WHERE (:query IS NULL OR :query = ''
                        OR LOWER(s.firstName) LIKE LOWER(CONCAT('%', :query, '%'))
                        OR LOWER(s.lastName) LIKE LOWER(CONCAT('%', :query, '%'))
                        OR LOWER(s.email) LIKE LOWER(CONCAT('%', :query, '%'))
                        OR LOWER(s.studentCode) LIKE LOWER(CONCAT('%', :query, '%')))
                    """
    )
    Page<Student> search(@Param("query") String query, Pageable pageable);
}
