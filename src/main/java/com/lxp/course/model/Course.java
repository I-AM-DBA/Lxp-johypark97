package com.lxp.course.model;

public class Course {
    private final Long courseId;
    private final String createdAt;

    private String courseTitle;
    private String description;
    private String updatedAt;
    private String deletedAt;
    private Boolean isPublic;
    private Boolean isDeleted;

    public Course(Long courseId, String courseTitle, String description, String createdAt,
            String updatedAt, String deletedAt, Boolean isPublic, Boolean isDeleted) {
        this.courseId = courseId;
        this.courseTitle = courseTitle;
        this.description = description;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.deletedAt = deletedAt;
        this.isPublic = isPublic;
        this.isDeleted = isDeleted;
    }

    public Course(String courseTitle) {
        courseId = 0L;
        createdAt = null;

        this.courseTitle = courseTitle;
    }

    public Long getCourseId() {
        return courseId;
    }

    public String getCreatedAt() {
        return createdAt;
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

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(String deletedAt) {
        this.deletedAt = deletedAt;
    }

    public Boolean getPublic() {
        return isPublic;
    }

    public void setPublic(Boolean aPublic) {
        isPublic = aPublic;
    }

    public Boolean getDeleted() {
        return isDeleted;
    }

    public void setDeleted(Boolean deleted) {
        isDeleted = deleted;
    }

    @Override
    public String toString() {
        // @formatter:off
        return "Course{"
                + "courseId=" + courseId
                + ", courseTitle='" + courseTitle + '\''
                + ", description='" + description + '\''
                + ", createdAt='" + createdAt + '\''
                + ", updatedAt='" + updatedAt + '\''
                + ", deletedAt='" + deletedAt + '\''
                + ", isPublic=" + isPublic
                + ", isDeleted=" + isDeleted
                + '}';
        // @formatter:on
    }
}
