package com.studentdemo.domain.enums;

/**
 * Letter grades derived from percentage. Thresholds live in {@link com.studentdemo.service.grade.GradeScale}.
 */
public enum Grade {
    A_PLUS("A+", "Outstanding"),
    A("A", "Excellent"),
    B_PLUS("B+", "Very Good"),
    B("B", "Good"),
    C("C", "Satisfactory"),
    D("D", "Pass"),
    F("F", "Fail"),
    NA("N/A", "Not Assessed");

    private final String label;
    private final String description;

    Grade(String label, String description) {
        this.label = label;
        this.description = description;
    }

    public String getLabel() {
        return label;
    }

    public String getDescription() {
        return description;
    }
}
