package com.studentdemo.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SubjectMarkRequest {

    @NotBlank
    @Size(max = 80)
    private String subjectName;

    @NotNull
    @Min(0)
    @Max(1000)
    private Integer marksObtained;

    @NotNull
    @Min(1)
    @Max(1000)
    private Integer maxMarks = 100;
}
