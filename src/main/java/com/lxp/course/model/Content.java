package com.lxp.course.model;

public class Content {
    private final Long contentId;
    private final Long sectionId;
    private final Long courseId;
    private final String createdAt;

    private String contentTitle;
    private String contentUrl;
    private Integer time;
    private String updatedAt;
    private String deletedAt;
    private Boolean isPublic;
    private Boolean isDeleted;
    private Boolean isFree;

    public Content(Long contentId, Long sectionId, Long courseId, String contentTitle,
            String contentUrl, Integer time, String createdAt, String updatedAt, String deletedAt,
            Boolean isPublic, Boolean isDeleted, Boolean isFree) {
        this.contentId = contentId;
        this.sectionId = sectionId;
        this.courseId = courseId;
        this.contentTitle = contentTitle;
        this.contentUrl = contentUrl;
        this.time = time;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.deletedAt = deletedAt;
        this.isPublic = isPublic;
        this.isDeleted = isDeleted;
        this.isFree = isFree;
    }

    public Content(Long sectionId, Long courseId, String contentTitle) {
        contentId = 0L;
        createdAt = null;

        this.sectionId = sectionId;
        this.courseId = courseId;
        this.contentTitle = contentTitle;
    }

    public Long getContentId() {
        return contentId;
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

    public String getContentTitle() {
        return contentTitle;
    }

    public void setContentTitle(String contentTitle) {
        this.contentTitle = contentTitle;
    }

    public String getContentUrl() {
        return contentUrl;
    }

    public void setContentUrl(String contentUrl) {
        this.contentUrl = contentUrl;
    }

    public Integer getTime() {
        return time;
    }

    public void setTime(Integer time) {
        this.time = time;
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

    public Boolean getFree() {
        return isFree;
    }

    public void setFree(Boolean free) {
        isFree = free;
    }

    @Override
    public String toString() {
        // @formatter:off
        return "Content{"
                + "contentId=" + contentId
                + ", sectionId=" + sectionId
                + ", courseId=" + courseId
                + ", contentTitle='" + contentTitle + '\''
                + ", contentUrl='" + contentUrl + '\''
                + ", time=" + time
                + ", createdAt='" + createdAt + '\''
                + ", updatedAt='" + updatedAt + '\''
                + ", deletedAt='" + deletedAt + '\''
                + ", isPublic=" + isPublic
                + ", isDeleted=" + isDeleted
                + ", isFree=" + isFree
                + '}';
        // @formatter:on
    }
}
