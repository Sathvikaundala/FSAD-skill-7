package com.university.course.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.university.course.entity.Course;
import com.university.course.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService service;

    // CREATE
    @PostMapping
    public ResponseEntity<?> addCourse(@RequestBody Course course) {

        Course saved = service.addCourse(course);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {

        List<Course> list = service.getAllCourses();
        return ResponseEntity.ok(list);
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getCourse(@PathVariable int id) {

        Optional<Course> course = service.getCourseById(id);

        if(course.isPresent())
            return ResponseEntity.ok(course.get());
        else
            return new ResponseEntity<>("Course Not Found", HttpStatus.NOT_FOUND);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable int id, @RequestBody Course course) {

        Optional<Course> existing = service.getCourseById(id);

        if(existing.isPresent()) {
            course.setCourseId(id);
            return ResponseEntity.ok(service.updateCourse(course));
        }

        return new ResponseEntity<>("Course Not Found", HttpStatus.NOT_FOUND);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable int id) {

        Optional<Course> existing = service.getCourseById(id);

        if(existing.isPresent()) {
            service.deleteCourse(id);
            return ResponseEntity.ok("Course Deleted Successfully");
        }

        return new ResponseEntity<>("Course Not Found", HttpStatus.NOT_FOUND);
    }

    // SEARCH BY TITLE
    @GetMapping("/search/{title}")
    public ResponseEntity<List<Course>> searchCourse(@PathVariable String title) {

        return ResponseEntity.ok(service.searchByTitle(title));
    }
}