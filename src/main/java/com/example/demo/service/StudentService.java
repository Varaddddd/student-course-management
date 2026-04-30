package com.example.demo.service;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public List<Student> getAllStudentsWithCourse() {
        return studentRepository.findAllStudentsWithCourse();
    }

    public Student getStudentById(int id) {
        return studentRepository.findById(id).orElseThrow();
    }

    public void saveStudent(Student student) {
        studentRepository.save(student);
    }

    public void updateStudent(int id, Student student) {
        student.setId(id);
        studentRepository.save(student);
    }

    public void deleteStudent(int id) {
        studentRepository.deleteById(id);
    }
}
