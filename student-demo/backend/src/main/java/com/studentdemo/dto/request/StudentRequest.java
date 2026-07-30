package com.studentdemo.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lombok.Data;

@Data
public class StudentRequest {

    @NotBlank
    @Size(max = 32)
    @Pattern(regexp = "^[A-Za-z0-9\\-]+$", message = "Student code may contain letters, numbers, and hyphens only")
    private String studentCode;

    @NotBlank
    @Size(max = 80)
    private String firstName;

    @NotBlank
    @Size(max = 80)
    private String lastName;

    @NotBlank
    @Email
    @Size(max = 160)
    private String email;

    @Size(max = 20)
    @Pattern(regexp = "^$|^[+]?[0-9\\-\\s()]{7,20}$", message = "Phone number format is invalid")
    private String phone;

    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;

    @NotNull
    private LocalDate enrollmentDate;

    @Valid
    private List<SubjectMarkRequest> subjectMarks = new ArrayList<>();
}
