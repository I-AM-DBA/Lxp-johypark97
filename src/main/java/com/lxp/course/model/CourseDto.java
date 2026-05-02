package com.lxp.course.model;

import java.time.LocalDateTime;

public class CourseDto {
    private final Long courseId;
    private String courseTitle;
    private String description;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;
    private final LocalDateTime deletedAt;
    private final Boolean isPublic;
    private final Boolean isDeleted;

    public CourseDto() {
        this(null);
    }

    public CourseDto(Long courseId) {
        this.courseId = courseId;

        createdAt = null;
        updatedAt = null;
        deletedAt = null;
        isPublic = false;
        isDeleted = false;
    }

    private CourseDto(Long courseId, String courseTitle, String description,
            LocalDateTime createdAt, LocalDateTime updatedAt, LocalDateTime deletedAt,
            Boolean isPublic, Boolean isDeleted) {
        this.courseId = courseId;
        this.courseTitle = courseTitle;
        this.description = description;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.deletedAt = deletedAt;
        this.isPublic = isPublic;
        this.isDeleted = isDeleted;
    }

    public static CourseDto from(Course course) {
        return new CourseDto(course.getCourseId(),
                course.getCourseTitle(),
                course.getDescription(),
                course.getCreatedAt(),
                course.getUpdatedAt(),
                course.getDeletedAt(),
                course.isPublic(),
                course.isDeleted());
    }

    public Course toCourse() {
        return new Course(courseId,
                courseTitle,
                description,
                createdAt,
                updatedAt,
                deletedAt,
                isPublic,
                isDeleted);
    }

    public Long getCourseId() {
        return courseId;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public void setCourseTitle(String courseTitle) {
        this.courseTitle = courseTitle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public Boolean isPublic() {
        return isPublic;
    }

    public Boolean isDeleted() {
        return isDeleted;
    }

    @Override
    public String toString() {
        // @formatter:off
        return "CourseDto{"
                + "courseId=" + courseId
                + ", courseTitle='" + courseTitle + '\''
                + ", description='" + description + '\''
                + ", createdAt=" + createdAt
                + ", updatedAt=" + updatedAt
                + ", deletedAt=" + deletedAt
                + ", isPublic=" + isPublic
                + ", isDeleted=" + isDeleted
                + '}';
        // @formatter:on
    }
}
