package com.studentdemo;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("local")
class StudentApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void listsSeededStudents() throws Exception {
        mockMvc.perform(get("/api/v1/students").param("size", "20"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalElements").value(org.hamcrest.Matchers.greaterThanOrEqualTo(8)));
    }

    @Test
    void createsStudentAndCalculatesGrade() throws Exception {
        String code = "STU-" + System.nanoTime();
        String body = """
                {
                  "studentCode": "%s",
                  "firstName": "Nova",
                  "lastName": "Test",
                  "email": "nova.%s@academy.edu",
                  "phone": "+91 90000 00001",
                  "dateOfBirth": "2006-01-01",
                  "enrollmentDate": "2024-06-01",
                  "subjectMarks": [
                    {"subjectName": "Mathematics", "marksObtained": 95, "maxMarks": 100},
                    {"subjectName": "Science", "marksObtained": 90, "maxMarks": 100}
                  ]
                }
                """.formatted(code, System.nanoTime());

        mockMvc.perform(post("/api/v1/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.percentage").value(92.50))
                .andExpect(jsonPath("$.grade").value("A_PLUS"))
                .andExpect(jsonPath("$.gradeLabel").value("A+"));
    }
}