package com.lxp.course.service;

import com.lxp.course.model.Course;
import com.lxp.course.model.CourseDto;
import com.lxp.course.repository.CourseRepository;
import java.util.List;
import java.util.Optional;

public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<CourseDto> getAllCourses() {
        return courseRepository.findAll().stream().map(CourseDto::from).toList();
    }

    public Optional<CourseDto> getCourseById(Long id) {
        return courseRepository.findById(id).map(CourseDto::from);
    }

    public Long createCourse(CourseDto courseDto) {
        return courseRepository.insertCourse(courseDto.toCourse());
    }

    public Long updateCourse(CourseDto courseDto) {
        Course course = courseRepository.findById(courseDto.getCourseId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Course with ID " + courseDto.getCourseId() + " does not exist."));

        if (course.isDeleted()) {
            throw new IllegalStateException(
                    "Cannot update a deleted course with ID " + courseDto.getCourseId());
        }

        return courseRepository.updateCourse(courseDto.toCourse());
    }

    public Long publishCourse(Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Course with ID " + courseId + " does not exist."));

        if (course.isDeleted()) {
            throw new IllegalStateException("Cannot publish a deleted course with ID " + courseId);
        }

        if (course.isPublic()) {
            throw new IllegalStateException(
                    "Course with ID " + courseId + " is already published.");
        }

        return courseRepository.publishCourse(courseId);
    }

    public Long deleteCourse(Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Course with ID " + courseId + " does not exist."));

        if (course.isDeleted()) {
            throw new IllegalStateException("Course with ID " + courseId + " is already deleted.");
        }

        return courseRepository.deleteCourse(courseId);
    }
}
