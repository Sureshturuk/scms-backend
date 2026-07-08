package com.scms.dto;

import java.util.List;
import java.util.Map;

/**
 * Aggregated statistics consumed by the Angular dashboard (cards + charts).
 */
public class DashboardStatsDTO {

    private long totalStudents;
    private long totalCourses;
    private long maleStudents;
    private long femaleStudents;
    private double averageAge;

    /** courseName -> number of students enrolled */
    private Map<String, Long> studentsByCourse;

    /** gender -> count, used for the pie chart */
    private Map<String, Long> studentsByGender;

    /** "yyyy-MM" -> count, used for the monthly registration trend chart */
    private Map<String, Long> monthlyRegistrations;

    private List<StudentResponseDTO> recentStudents;

    public DashboardStatsDTO() {
    }

    public DashboardStatsDTO(long totalStudents, long totalCourses, long maleStudents, long femaleStudents,
                              double averageAge, Map<String, Long> studentsByCourse,
                              Map<String, Long> studentsByGender, Map<String, Long> monthlyRegistrations,
                              List<StudentResponseDTO> recentStudents) {
        this.totalStudents = totalStudents;
        this.totalCourses = totalCourses;
        this.maleStudents = maleStudents;
        this.femaleStudents = femaleStudents;
        this.averageAge = averageAge;
        this.studentsByCourse = studentsByCourse;
        this.studentsByGender = studentsByGender;
        this.monthlyRegistrations = monthlyRegistrations;
        this.recentStudents = recentStudents;
    }

    public long getTotalStudents() {
        return totalStudents;
    }

    public void setTotalStudents(long totalStudents) {
        this.totalStudents = totalStudents;
    }

    public long getTotalCourses() {
        return totalCourses;
    }

    public void setTotalCourses(long totalCourses) {
        this.totalCourses = totalCourses;
    }

    public long getMaleStudents() {
        return maleStudents;
    }

    public void setMaleStudents(long maleStudents) {
        this.maleStudents = maleStudents;
    }

    public long getFemaleStudents() {
        return femaleStudents;
    }

    public void setFemaleStudents(long femaleStudents) {
        this.femaleStudents = femaleStudents;
    }

    public double getAverageAge() {
        return averageAge;
    }

    public void setAverageAge(double averageAge) {
        this.averageAge = averageAge;
    }

    public Map<String, Long> getStudentsByCourse() {
        return studentsByCourse;
    }

    public void setStudentsByCourse(Map<String, Long> studentsByCourse) {
        this.studentsByCourse = studentsByCourse;
    }

    public Map<String, Long> getStudentsByGender() {
        return studentsByGender;
    }

    public void setStudentsByGender(Map<String, Long> studentsByGender) {
        this.studentsByGender = studentsByGender;
    }

    public Map<String, Long> getMonthlyRegistrations() {
        return monthlyRegistrations;
    }

    public void setMonthlyRegistrations(Map<String, Long> monthlyRegistrations) {
        this.monthlyRegistrations = monthlyRegistrations;
    }

    public List<StudentResponseDTO> getRecentStudents() {
        return recentStudents;
    }

    public void setRecentStudents(List<StudentResponseDTO> recentStudents) {
        this.recentStudents = recentStudents;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private long totalStudents;
        private long totalCourses;
        private long maleStudents;
        private long femaleStudents;
        private double averageAge;
        private Map<String, Long> studentsByCourse;
        private Map<String, Long> studentsByGender;
        private Map<String, Long> monthlyRegistrations;
        private List<StudentResponseDTO> recentStudents;

        public Builder totalStudents(long totalStudents) {
            this.totalStudents = totalStudents;
            return this;
        }

        public Builder totalCourses(long totalCourses) {
            this.totalCourses = totalCourses;
            return this;
        }

        public Builder maleStudents(long maleStudents) {
            this.maleStudents = maleStudents;
            return this;
        }

        public Builder femaleStudents(long femaleStudents) {
            this.femaleStudents = femaleStudents;
            return this;
        }

        public Builder averageAge(double averageAge) {
            this.averageAge = averageAge;
            return this;
        }

        public Builder studentsByCourse(Map<String, Long> studentsByCourse) {
            this.studentsByCourse = studentsByCourse;
            return this;
        }

        public Builder studentsByGender(Map<String, Long> studentsByGender) {
            this.studentsByGender = studentsByGender;
            return this;
        }

        public Builder monthlyRegistrations(Map<String, Long> monthlyRegistrations) {
            this.monthlyRegistrations = monthlyRegistrations;
            return this;
        }

        public Builder recentStudents(List<StudentResponseDTO> recentStudents) {
            this.recentStudents = recentStudents;
            return this;
        }

        public DashboardStatsDTO build() {
            return new DashboardStatsDTO(totalStudents, totalCourses, maleStudents, femaleStudents, averageAge,
                    studentsByCourse, studentsByGender, monthlyRegistrations, recentStudents);
        }
    }
}