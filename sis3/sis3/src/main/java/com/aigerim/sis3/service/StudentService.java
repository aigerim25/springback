package com.aigerim.sis3.service;

import com.aigerim.sis3.entity.StudentInf;
import com.aigerim.sis3.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repo;
    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<StudentInf> getTopStudents (double overallGrade) {
        if (overallGrade >= 95 || overallGrade <= 100) {
            return repo.findByOverallGradeGreaterThan(overallGrade);
        }
        return repo.findAll();
    }
    public List<StudentInf> getAvgStudents (double overallGrade) {
        if(overallGrade >= 60 || overallGrade <= 75) {
            return repo.findByOverallGradeLessThan(overallGrade);
        }
        return repo.findAll();
    }
    public List<StudentInf> getAllStudents () {
        return repo.findAll();
    }
    public StudentInf createStudents(StudentInf st) {
        return repo.save(st);
    }
}
