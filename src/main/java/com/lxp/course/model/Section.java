package com.lxp.course.model;

public class Section {
    private final Long sectionId;
    private final Long courseId;
    private final String createdAt;

    private String sectionTitle;
    private String updatedAt;
    private String deletedAt;
    private Boolean isPublic;
    private Boolean isDeleted;

    public Section(Long sectionId, Long courseId, String sectionTitle, String createdAt,
            String updatedAt, String deletedAt, Boolean isPublic, Boolean isDeleted) {
        this.sectionId = sectionId;
        this.courseId = courseId;
        this.sectionTitle = sectionTitle;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.deletedAt = deletedAt;
        this.isPublic = isPublic;
        this.isDeleted = isDeleted;
    }

    public Section(Long courseId, String sectionTitle) {
        sectionId = 0L;
        createdAt = null;

        this.courseId = courseId;
        this.sectionTitle = sectionTitle;
    }

    public Long getSectionId() {
        return sectionId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public String getSectionTitle() {
        return sectionTitle;
    }

    public void setSectionTitle(String sectionTitle) {
        this.sectionTitle = sectionTitle;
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
        return "Section{"
                + "sectionId=" + sectionId
                + ", courseId=" + courseId
                + ", sectionTitle='" + sectionTitle + '\''
                + ", createdAt='" + createdAt + '\''
                + ", updatedAt='" + updatedAt + '\''
                + ", deletedAt='" + deletedAt + '\''
                + ", isPublic=" + isPublic
                + ", isDeleted=" + isDeleted
                + '}';
        // @formatter:on
    }
}
