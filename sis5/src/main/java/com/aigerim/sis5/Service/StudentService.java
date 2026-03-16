package com.aigerim.sis5.Service;

import com.aigerim.sis5.Entity.StudentEntity;
import com.aigerim.sis5.Exceptions.ResourceNotFoundException;
import com.aigerim.sis5.Repository.StudentRepository;
import com.aigerim.sis5.dto.StudentRequest;
import com.aigerim.sis5.dto.StudentResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;
    public Page<StudentResponse> getAllStudents(Pageable pageable) {
        return studentRepository.findAll(pageable)
                .map(student -> new StudentResponse(
                        student.getId(),
                        student.getMajor(),
                        student.getName(),
                        student.getOverall_grade(),
                        student.getYear()
                ));
    }
    public StudentResponse getStudentById(Long id) {
        StudentEntity student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student with id" + id + "not found"));
        return new StudentResponse(
                student.getId(),
                student.getMajor(),
                student.getName(),
                student.getOverall_grade(),
                student.getYear()
        );
    }
    public StudentResponse createStudent(StudentRequest request) {
        StudentEntity entity = new StudentEntity();
        entity.setName(request.getName());
        entity.setMajor(request.getMajor());
        entity.setYear(request.getYear());
        entity.setOverall_grade(request.getOverall_grade());

        StudentEntity saved = studentRepository.save(entity);
        return new StudentResponse(
                saved.getId(),
                saved.getMajor(),
                saved.getName(),
                saved.getOverall_grade(),
                saved.getYear()
        );

    }
}

