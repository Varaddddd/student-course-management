package com.example.demo.controller;

import com.example.demo.model.Student;
import com.example.demo.service.CourseService;
import com.example.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class StudentController {

    @Autowired private StudentService studentService;
    @Autowired private CourseService courseService;

    @GetMapping("/")
    public String home() { return "redirect:/students"; }

    // ─── List all students (with join) ────────────────
    @GetMapping("/students")
    public String listStudents(Model model) {
        model.addAttribute("students", studentService.getAllStudentsWithCourse());
        return "student/list";
    }

    // ─── Show Add Form ─────────────────────────────────
    @GetMapping("/students/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("courses", courseService.getAllCourses());
        return "student/add";
    }

    // ─── Save Student ──────────────────────────────────
    @PostMapping("/students/add")
    public String saveStudent(@ModelAttribute Student student,
                              @RequestParam int courseId,
                              RedirectAttributes ra) {
        try {
            student.setCourse(courseService.getCourseById(courseId));
            studentService.saveStudent(student);
            ra.addFlashAttribute("success", "Student added successfully!");
        } catch (DataIntegrityViolationException e) {
            ra.addFlashAttribute("error", "Email already exists! Please use a different email.");
            return "redirect:/students/add";
        }
        return "redirect:/students";
    }

    // ─── Show Edit Form ────────────────────────────────
    @GetMapping("/students/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        model.addAttribute("student", studentService.getStudentById(id));
        model.addAttribute("courses", courseService.getAllCourses());
        return "student/edit";
    }

    // ─── Update Student ────────────────────────────────
    @PostMapping("/students/edit/{id}")
    public String updateStudent(@PathVariable int id,
                                @ModelAttribute Student student,
                                @RequestParam int courseId,
                                RedirectAttributes ra) {
        try {
            student.setCourse(courseService.getCourseById(courseId));
            studentService.updateStudent(id, student);
            ra.addFlashAttribute("success", "Student updated successfully!");
        } catch (DataIntegrityViolationException e) {
            ra.addFlashAttribute("error", "Email already exists!");
            return "redirect:/students/edit/" + id;
        }
        return "redirect:/students";
    }

    // ─── Delete Student ────────────────────────────────
    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable int id, RedirectAttributes ra) {
        studentService.deleteStudent(id);
        ra.addFlashAttribute("success", "Student deleted.");
        return "redirect:/students";
    }
}