package com.studentdemo.dto.response;

import com.studentdemo.domain.enums.Grade;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class StudentResponse {
    Long id;
    String studentCode;
    String firstName;
    String lastName;
    String fullName;
    String email;
    String phone;
    LocalDate dateOfBirth;
    LocalDate enrollmentDate;
    List<SubjectMarkResponse> subjectMarks;
    int totalMarksObtained;
    int totalMaxMarks;
    BigDecimal percentage;
    Grade grade;
    String gradeLabel;
    String gradeDescription;
    Instant createdAt;
    Instant updatedAt;
}
