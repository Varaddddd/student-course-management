package com.example.demo;

import com.example.demo.model.Course;
import com.example.demo.repository.CourseRepository;
import com.example.demo.service.CourseService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CourseServiceTest {

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private CourseService courseService;

    @Test
    public void testGetAllCourses() {
        Course c1 = new Course(); c1.setCourseName("CS");
        Course c2 = new Course(); c2.setCourseName("DS");
        when(courseRepository.findAll()).thenReturn(Arrays.asList(c1, c2));

        List<Course> result = courseService.getAllCourses();
        assertEquals(2, result.size());
        verify(courseRepository, times(1)).findAll();
    }

    @Test
    public void testSaveCourse() {
        Course c = new Course(); c.setCourseName("Web Dev");
        courseService.saveCourse(c);
        verify(courseRepository, times(1)).save(c);
    }
}