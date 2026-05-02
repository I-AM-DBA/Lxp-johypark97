package com.lxp.course.controller;

import com.lxp.course.model.CourseDto;
import com.lxp.course.service.CourseService;
import java.util.Objects;
import java.util.Optional;

public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    public void printAllCourses() {
        System.out.println("-------- All Courses --------");

        courseService.getAllCourses().forEach(System.out::println);
    }

    public void printCourse(Long courseId) {
        checkCourseId(courseId);

        Optional<CourseDto> courseDtoOptional = courseService.getCourseById(courseId);
        if (courseDtoOptional.isEmpty()) {
            System.out.println("Course with ID " + courseId + " not found.");
            return;
        }

        printCourseDetails(courseDtoOptional.get());
    }

    public void createCourse(CourseDto courseDto) {
        Objects.requireNonNull(courseDto, "Course data must not be null");
        checkCourseTitle(courseDto.getCourseTitle());

        Long createdCourseId = courseService.createCourse(courseDto);
        System.out.println("Created Course ID: " + createdCourseId);
    }

    public void updateCourse(CourseDto courseDto) {
        Objects.requireNonNull(courseDto, "Course data must not be null");
        checkCourseId(courseDto.getCourseId());
        checkCourseTitle(courseDto.getCourseTitle());

        Long updatedCourseId = courseService.updateCourse(courseDto);
        System.out.println("Updated Course ID: " + updatedCourseId);
    }

    public void publishCourse(Long courseId) {
        checkCourseId(courseId);

        Long publishedCourseId = courseService.publishCourse(courseId);
        System.out.println("Published Course ID: " + publishedCourseId);
    }

    public void deleteCourse(Long courseId) {
        checkCourseId(courseId);

        Long deletedCourseId = courseService.deleteCourse(courseId);
        System.out.println("Deleted Course ID: " + deletedCourseId);
    }

    private void checkCourseId(Long courseId) {
        Objects.requireNonNull(courseId, "Course ID must not be null");

        if (courseId <= 0) {
            throw new IllegalArgumentException("Course ID must be a positive number");
        }
    }

    private void checkCourseTitle(String courseTitle) {
        Objects.requireNonNull(courseTitle, "Course title must not be null");

        if (courseTitle.isBlank()) {
            throw new IllegalArgumentException("Course title must not be null or blank");
        }
    }

    private void printCourseDetails(CourseDto courseDto) {
        System.out.println("-------- Course Details --------");
        System.out.println("ID: " + courseDto.getCourseId());
        System.out.println("Title: " + courseDto.getCourseTitle());
        System.out.println("Description: " + courseDto.getDescription());
        System.out.println("Created At: " + courseDto.getCreatedAt());
        System.out.println("Updated At: " + courseDto.getUpdatedAt());
        System.out.println("Deleted At: " + courseDto.getDeletedAt());
        System.out.println("Is Public: " + courseDto.isPublic());
        System.out.println("Is Deleted: " + courseDto.isDeleted());
    }
}
