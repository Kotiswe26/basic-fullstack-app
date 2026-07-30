package com.studentdemo.service.grade;

import com.studentdemo.domain.entity.SubjectMark;
import com.studentdemo.domain.enums.Grade;
import com.studentdemo.domain.model.AcademicSummary;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collection;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * Calculates totals, percentage, and letter grade from subject marks (SRP).
 */
@Service
@RequiredArgsConstructor
public class AcademicSummaryCalculator {

    private final GradeScale gradeScale;

    public AcademicSummary calculate(Collection<SubjectMark> marks) {
        if (marks == null || marks.isEmpty()) {
            return new AcademicSummary(0, 0, BigDecimal.ZERO.setScale(2), Grade.NA);
        }

        int obtained = 0;
        int max = 0;
        for (SubjectMark mark : marks) {
            obtained += mark.getMarksObtained();
            max += mark.getMaxMarks();
        }

        BigDecimal percentage = max == 0
                ? BigDecimal.ZERO.setScale(2)
                : BigDecimal.valueOf(obtained)
                        .multiply(BigDecimal.valueOf(100))
                        .divide(BigDecimal.valueOf(max), 2, RoundingMode.HALF_UP);

        return new AcademicSummary(obtained, max, percentage, gradeScale.fromPercentage(percentage));
    }
}
