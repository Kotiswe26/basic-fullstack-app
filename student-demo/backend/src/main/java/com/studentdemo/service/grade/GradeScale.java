package com.studentdemo.service.grade;

import com.studentdemo.domain.enums.Grade;
import java.math.BigDecimal;
import java.math.RoundingMode;
import org.springframework.stereotype.Component;

/**
 * Single source of truth for letter-grade thresholds (Open/Closed: extend via new strategy bean if needed).
 */
@Component
public class GradeScale {

    public Grade fromPercentage(BigDecimal percentage) {
        if (percentage == null) {
            return Grade.NA;
        }
        BigDecimal value = percentage.setScale(2, RoundingMode.HALF_UP);
        if (value.compareTo(BigDecimal.valueOf(90)) >= 0) {
            return Grade.A_PLUS;
        }
        if (value.compareTo(BigDecimal.valueOf(80)) >= 0) {
            return Grade.A;
        }
        if (value.compareTo(BigDecimal.valueOf(70)) >= 0) {
            return Grade.B_PLUS;
        }
        if (value.compareTo(BigDecimal.valueOf(60)) >= 0) {
            return Grade.B;
        }
        if (value.compareTo(BigDecimal.valueOf(50)) >= 0) {
            return Grade.C;
        }
        if (value.compareTo(BigDecimal.valueOf(40)) >= 0) {
            return Grade.D;
        }
        return Grade.F;
    }
}
