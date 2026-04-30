package com.example.demo;

import com.example.demo.model.Course;
import com.example.demo.model.Student;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired CourseRepository courseRepository;
    @Autowired StudentRepository studentRepository;

    @Override
    public void run(String... args) {
        // Only insert if tables are empty
        if (courseRepository.count() == 0) {
            Course c1 = new Course(); c1.setCourseName("Computer Science");   c1.setDuration("4 years"); c1.setDescription("CS fundamentals");
            Course c2 = new Course(); c2.setCourseName("Data Science");       c2.setDuration("3 years"); c2.setDescription("ML and analytics");
            Course c3 = new Course(); c3.setCourseName("Web Development");    c3.setDuration("2 years"); c3.setDescription("Frontend & backend");
            Course c4 = new Course(); c4.setCourseName("Cybersecurity");      c4.setDuration("3 years"); c4.setDescription("Network security");
            Course c5 = new Course(); c5.setCourseName("AI & Robotics");      c5.setDuration("4 years"); c5.setDescription("AI systems");
            Course c6 = new Course(); c6.setCourseName("Cloud Computing");    c6.setDuration("2 years"); c6.setDescription("AWS, Azure, GCP");
            Course c7 = new Course(); c7.setCourseName("Mobile Development"); c7.setDuration("2 years"); c7.setDescription("iOS and Android");
            Course c8 = new Course(); c8.setCourseName("Database Systems");   c8.setDuration("3 years"); c8.setDescription("SQL and NoSQL");
            Course c9 = new Course(); c9.setCourseName("DevOps");             c9.setDuration("2 years"); c9.setDescription("CI/CD pipelines");
            Course c10= new Course(); c10.setCourseName("UI/UX Design");      c10.setDuration("2 years"); c10.setDescription("Design principles");
            courseRepository.save(c1); courseRepository.save(c2);
            courseRepository.save(c3); courseRepository.save(c4);
            courseRepository.save(c5); courseRepository.save(c6);
            courseRepository.save(c7); courseRepository.save(c8);
            courseRepository.save(c9); courseRepository.save(c10);

            Student s1 = new Student(); s1.setName("Alice");   s1.setEmail("alice@email.com");   s1.setCourse(c1);
            Student s2 = new Student(); s2.setName("Bob");     s2.setEmail("bob@email.com");     s2.setCourse(c2);
            Student s3 = new Student(); s3.setName("Charlie"); s3.setEmail("charlie@email.com"); s3.setCourse(c3);
            Student s4 = new Student(); s4.setName("Diana");   s4.setEmail("diana@email.com");   s4.setCourse(c4);
            Student s5 = new Student(); s5.setName("Eve");     s5.setEmail("eve@email.com");     s5.setCourse(c5);
            Student s6 = new Student(); s6.setName("Frank");   s6.setEmail("frank@email.com");   s6.setCourse(c6);
            Student s7 = new Student(); s7.setName("Grace");   s7.setEmail("grace@email.com");   s7.setCourse(c7);
            Student s8 = new Student(); s8.setName("Henry");   s8.setEmail("henry@email.com");   s8.setCourse(c8);
            Student s9 = new Student(); s9.setName("Ivy");     s9.setEmail("ivy@email.com");     s9.setCourse(c9);
            Student s10= new Student(); s10.setName("Jack");   s10.setEmail("jack@email.com");   s10.setCourse(c10);
            studentRepository.save(s1); studentRepository.save(s2);
            studentRepository.save(s3); studentRepository.save(s4);
            studentRepository.save(s5); studentRepository.save(s6);
            studentRepository.save(s7); studentRepository.save(s8);
            studentRepository.save(s9); studentRepository.save(s10);
        }
    }
}