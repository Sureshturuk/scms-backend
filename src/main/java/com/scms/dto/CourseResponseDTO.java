package com.scms.dto;

import java.math.BigDecimal;

/**
 * Outgoing representation of a Course, including a computed count of
 * currently enrolled students.
 */
public class CourseResponseDTO {

    private Long id;
    private String courseName;
    private String courseCode;
    private String duration;
    private BigDecimal fee;
    private String description;
    private long enrolledStudents;

    public CourseResponseDTO() {
    }

    public CourseResponseDTO(Long id, String courseName, String courseCode, String duration,
                              BigDecimal fee, String description, long enrolledStudents) {
        this.id = id;
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.duration = duration;
        this.fee = fee;
        this.description = description;
        this.enrolledStudents = enrolledStudents;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public BigDecimal getFee() {
        return fee;
    }

    public void setFee(BigDecimal fee) {
        this.fee = fee;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public long getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(long enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private String courseName;
        private String courseCode;
        private String duration;
        private BigDecimal fee;
        private String description;
        private long enrolledStudents;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder courseName(String courseName) {
            this.courseName = courseName;
            return this;
        }

        public Builder courseCode(String courseCode) {
            this.courseCode = courseCode;
            return this;
        }

        public Builder duration(String duration) {
            this.duration = duration;
            return this;
        }

        public Builder fee(BigDecimal fee) {
            this.fee = fee;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder enrolledStudents(long enrolledStudents) {
            this.enrolledStudents = enrolledStudents;
            return this;
        }

        public CourseResponseDTO build() {
            return new CourseResponseDTO(id, courseName, courseCode, duration, fee, description, enrolledStudents);
        }
    }
}