package com.example.demo.controller;

import com.example.demo.model.Course;
import com.example.demo.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CourseController {

    @Autowired private CourseService courseService;

    // ─── List Courses ──────────────────────────────────
    @GetMapping("/courses")
    public String listCourses(Model model) {
        model.addAttribute("courses", courseService.getAllCourses());
        return "course/list";
    }

    // ─── Show Add Form ─────────────────────────────────
    @GetMapping("/courses/add")
    public String showAddForm(Model model) {
        model.addAttribute("course", new Course());
        return "course/add";
    }

    // ─── Save Course ───────────────────────────────────
    @PostMapping("/courses/add")
    public String saveCourse(@ModelAttribute Course course, RedirectAttributes ra) {
        try {
            courseService.saveCourse(course);
            ra.addFlashAttribute("success", "Course added successfully!");
        } catch (DataIntegrityViolationException e) {
            ra.addFlashAttribute("error", "Course name already exists!");
            return "redirect:/courses/add";
        }
        return "redirect:/courses";
    }

    // ─── Show Edit Form ────────────────────────────────
    @GetMapping("/courses/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        model.addAttribute("course", courseService.getCourseById(id));
        return "course/edit";
    }

    // ─── Update Course ─────────────────────────────────
    @PostMapping("/courses/edit/{id}")
    public String updateCourse(@PathVariable int id,
                               @ModelAttribute Course course,
                               RedirectAttributes ra) {
        courseService.updateCourse(id, course);
        ra.addFlashAttribute("success", "Course updated successfully!");
        return "redirect:/courses";
    }

    // ─── Delete Course ─────────────────────────────────
    @GetMapping("/courses/delete/{id}")
    public String deleteCourse(@PathVariable int id, RedirectAttributes ra) {
        try {
            courseService.deleteCourse(id);
            ra.addFlashAttribute("success", "Course deleted.");
        } catch (DataIntegrityViolationException e) {
            ra.addFlashAttribute("error", "Cannot delete course with enrolled students!");
        }
        return "redirect:/courses";
    }
}