package com.studentdemo.domain.model;

import com.studentdemo.domain.enums.Grade;
import java.math.BigDecimal;

/**
 * Immutable result of aggregating subject marks into totals and a letter grade.
 */
public record AcademicSummary(
        int totalMarksObtained,
        int totalMaxMarks,
        BigDecimal percentage,
        Grade grade
) {
}
