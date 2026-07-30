package com.studentdemo.dto.response;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class SubjectMarkResponse {
    Long id;
    String subjectName;
    Integer marksObtained;
    Integer maxMarks;
}
