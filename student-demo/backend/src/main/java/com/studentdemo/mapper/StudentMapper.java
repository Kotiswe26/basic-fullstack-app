package com.studentdemo.mapper;

import com.studentdemo.domain.entity.Student;
import com.studentdemo.domain.entity.SubjectMark;
import com.studentdemo.domain.model.AcademicSummary;
import com.studentdemo.dto.request.StudentRequest;
import com.studentdemo.dto.request.SubjectMarkRequest;
import com.studentdemo.dto.response.StudentResponse;
import com.studentdemo.dto.response.SubjectMarkResponse;
import com.studentdemo.service.grade.AcademicSummaryCalculator;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StudentMapper {

    private final AcademicSummaryCalculator academicSummaryCalculator;

    public Student toEntity(StudentRequest request) {
        Student student = Student.builder()
                .studentCode(request.getStudentCode().trim())
                .firstName(request.getFirstName().trim())
                .lastName(request.getLastName().trim())
                .email(request.getEmail().trim().toLowerCase())
                .phone(blankToNull(request.getPhone()))
                .dateOfBirth(request.getDateOfBirth())
                .enrollmentDate(request.getEnrollmentDate())
                .build();
        student.replaceSubjectMarks(toSubjectMarks(request.getSubjectMarks()));
        return student;
    }

    public void updateEntity(Student student, StudentRequest request) {
        student.setStudentCode(request.getStudentCode().trim());
        student.setFirstName(request.getFirstName().trim());
        student.setLastName(request.getLastName().trim());
        student.setEmail(request.getEmail().trim().toLowerCase());
        student.setPhone(blankToNull(request.getPhone()));
        student.setDateOfBirth(request.getDateOfBirth());
        student.setEnrollmentDate(request.getEnrollmentDate());
        student.replaceSubjectMarks(toSubjectMarks(request.getSubjectMarks()));
    }

    public StudentResponse toResponse(Student student) {
        AcademicSummary summary = academicSummaryCalculator.calculate(student.getSubjectMarks());
        return StudentResponse.builder()
                .id(student.getId())
                .studentCode(student.getStudentCode())
                .firstName(student.getFirstName())
                .lastName(student.getLastName())
                .fullName(student.getFullName())
                .email(student.getEmail())
                .phone(student.getPhone())
                .dateOfBirth(student.getDateOfBirth())
                .enrollmentDate(student.getEnrollmentDate())
                .subjectMarks(toSubjectMarkResponses(student.getSubjectMarks()))
                .totalMarksObtained(summary.totalMarksObtained())
                .totalMaxMarks(summary.totalMaxMarks())
                .percentage(summary.percentage())
                .grade(summary.grade())
                .gradeLabel(summary.grade().getLabel())
                .gradeDescription(summary.grade().getDescription())
                .createdAt(student.getCreatedAt())
                .updatedAt(student.getUpdatedAt())
                .build();
    }

    private List<SubjectMark> toSubjectMarks(List<SubjectMarkRequest> requests) {
        if (requests == null) {
            return List.of();
        }
        return requests.stream()
                .map(req -> SubjectMark.builder()
                        .subjectName(req.getSubjectName().trim())
                        .marksObtained(req.getMarksObtained())
                        .maxMarks(req.getMaxMarks() == null ? 100 : req.getMaxMarks())
                        .build())
                .toList();
    }

    private List<SubjectMarkResponse> toSubjectMarkResponses(List<SubjectMark> marks) {
        return marks.stream()
                .map(mark -> SubjectMarkResponse.builder()
                        .id(mark.getId())
                        .subjectName(mark.getSubjectName())
                        .marksObtained(mark.getMarksObtained())
                        .maxMarks(mark.getMaxMarks())
                        .build())
                .toList();
    }

    private String blankToNull(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }
}
