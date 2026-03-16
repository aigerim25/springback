package com.aigerim.sis3.repository;
import com.aigerim.sis3.entity.StudentInf;

import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;

public interface StudentRepository extends JpaRepository<StudentInf, Long> {
    List<StudentInf> findByYearGreaterThan(int year);

    List<StudentInf> findByOverallGradeGreaterThan(double overallGrade);
    List<StudentInf> findByYearLessThan(int year);
    List<StudentInf> findByOverallGradeLessThan(double overallGrade);
    List<StudentInf> getAllBy(Long id);
}
