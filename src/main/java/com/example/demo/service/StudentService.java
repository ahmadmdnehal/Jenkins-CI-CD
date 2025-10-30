package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepo;

@Service
public class StudentService {
    
    @Autowired
    private StudentRepo studentRepo;

    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    public Student findById(Long id) {
        return studentRepo.findById(id).orElse(null);
    }

    public Student addorupdate(Student student) {
    if (student.getId() != null) {
        Optional<Student> existingStudentOpt = studentRepo.findById(student.getId());
        if (existingStudentOpt.isPresent()) {
            Student existingStudent = existingStudentOpt.get();
            existingStudent.setName(student.getName());
            existingStudent.setEmail(student.getEmail());
            return studentRepo.save(existingStudent);
        }
    }
    return studentRepo.save(student);
}
}
