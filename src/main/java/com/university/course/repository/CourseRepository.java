package com.university.course.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.university.course.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Integer> {

    List<Course> findByTitle(String title);

}