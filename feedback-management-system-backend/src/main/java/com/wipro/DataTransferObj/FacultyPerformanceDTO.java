package com.wipro.DataTransferObj;

public class FacultyPerformanceDTO {

    private String facultyName;

    private Double averageRating;

    public FacultyPerformanceDTO(
            String facultyName,
            Double averageRating
    ) {

        this.facultyName = facultyName;

        this.averageRating = averageRating;
    }

    public String getFacultyName() {
        return facultyName;
    }

    public void setFacultyName(
            String facultyName
    ) {
        this.facultyName = facultyName;
    }

    public Double getAverageRating() {
        return averageRating;
    }

    public void setAverageRating(
            Double averageRating
    ) {
        this.averageRating = averageRating;
    }
}