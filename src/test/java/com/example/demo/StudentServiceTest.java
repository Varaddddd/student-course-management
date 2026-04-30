package com.example.demo;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.StudentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    public void testGetAllStudents() {
        Student s1 = new Student(); s1.setName("Alice");
        Student s2 = new Student(); s2.setName("Bob");
        when(studentRepository.findAll()).thenReturn(Arrays.asList(s1, s2));

        List<Student> result = studentService.getAllStudents();
        assertEquals(2, result.size());
        verify(studentRepository, times(1)).findAll();
    }

    @Test
    public void testSaveStudent() {
        Student s = new Student(); s.setName("Alice"); s.setEmail("alice@email.com");
        studentService.saveStudent(s);
        verify(studentRepository, times(1)).save(s);
    }

    @Test
    public void testGetStudentById() {
        Student s = new Student(); s.setId(1); s.setName("Alice");
        when(studentRepository.findById(1)).thenReturn(Optional.of(s));

        Student result = studentService.getStudentById(1);
        assertEquals("Alice", result.getName());
    }

    @Test
    public void testDeleteStudent() {
        studentService.deleteStudent(1);
        verify(studentRepository, times(1)).deleteById(1);
    }
}