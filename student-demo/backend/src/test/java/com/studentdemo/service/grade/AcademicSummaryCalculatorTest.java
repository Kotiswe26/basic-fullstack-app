package com.studentdemo.service.grade;

import static org.assertj.core.api.Assertions.assertThat;

import com.studentdemo.domain.entity.SubjectMark;
import com.studentdemo.domain.enums.Grade;
import com.studentdemo.domain.model.AcademicSummary;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AcademicSummaryCalculatorTest {

    private AcademicSummaryCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new AcademicSummaryCalculator(new GradeScale());
    }

    @Test
    void calculatesOutstandingGrade() {
        AcademicSummary summary = calculator.calculate(List.of(
                SubjectMark.builder().subjectName("Math").marksObtained(95).maxMarks(100).build(),
                SubjectMark.builder().subjectName("Science").marksObtained(92).maxMarks(100).build()
        ));

        assertThat(summary.totalMarksObtained()).isEqualTo(187);
        assertThat(summary.totalMaxMarks()).isEqualTo(200);
        assertThat(summary.percentage()).isEqualByComparingTo("93.50");
        assertThat(summary.grade()).isEqualTo(Grade.A_PLUS);
    }

    @Test
    void returnsNaWhenNoMarks() {
        AcademicSummary summary = calculator.calculate(List.of());
        assertThat(summary.grade()).isEqualTo(Grade.NA);
        assertThat(summary.percentage()).isEqualByComparingTo("0.00");
    }

    @Test
    void calculatesFailGrade() {
        AcademicSummary summary = calculator.calculate(List.of(
                SubjectMark.builder().subjectName("Math").marksObtained(30).maxMarks(100).build()
        ));
        assertThat(summary.grade()).isEqualTo(Grade.F);
    }
}
