package com.studentdemo.service.grade;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import com.studentdemo.domain.enums.Grade;
import java.math.BigDecimal;

class GradeScaleTest {

    private final GradeScale gradeScale = new GradeScale();

    @ParameterizedTest
    @CsvSource({
            "90.00, A_PLUS",
            "89.99, A",
            "70.00, B_PLUS",
            "60.00, B",
            "50.00, C",
            "40.00, D",
            "39.99, F"
    })
    void mapsThresholds(String percentage, Grade expected) {
        assertThat(gradeScale.fromPercentage(new BigDecimal(percentage))).isEqualTo(expected);
    }
}
