package com.studentdemo.config;

import com.studentdemo.domain.entity.Student;
import com.studentdemo.domain.entity.SubjectMark;
import com.studentdemo.repository.StudentRepository;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class SampleDataLoader implements CommandLineRunner {

    private final StudentRepository studentRepository;

    @Override
    public void run(String... args) {
        if (studentRepository.count() > 0) {
            return;
        }
        log.info("Seeding sample student data...");
        studentRepository.saveAll(List.of(
                student("STU-1001", "Aanya", "Sharma", "aanya.sharma@academy.edu", "+91 98765 41001",
                        LocalDate.of(2006, 3, 14), LocalDate.of(2024, 6, 1),
                        marks(92, 88, 95, 84, 90)),
                student("STU-1002", "Rohan", "Mehta", "rohan.mehta@academy.edu", "+91 98765 41002",
                        LocalDate.of(2005, 11, 2), LocalDate.of(2024, 6, 1),
                        marks(78, 81, 74, 69, 85)),
                student("STU-1003", "Priya", "Nair", "priya.nair@academy.edu", "+91 98765 41003",
                        LocalDate.of(2006, 7, 21), LocalDate.of(2024, 6, 3),
                        marks(65, 70, 68, 72, 75)),
                student("STU-1004", "Kabir", "Singh", "kabir.singh@academy.edu", "+91 98765 41004",
                        LocalDate.of(2005, 1, 9), LocalDate.of(2023, 8, 15),
                        marks(55, 48, 52, 60, 58)),
                student("STU-1005", "Ishita", "Verma", "ishita.verma@academy.edu", "+91 98765 41005",
                        LocalDate.of(2006, 9, 30), LocalDate.of(2024, 6, 5),
                        marks(98, 96, 94, 97, 99)),
                student("STU-1006", "Arjun", "Patel", "arjun.patel@academy.edu", "+91 98765 41006",
                        LocalDate.of(2005, 5, 18), LocalDate.of(2023, 8, 15),
                        marks(42, 38, 45, 40, 36)),
                student("STU-1007", "Meera", "Iyer", "meera.iyer@academy.edu", "+91 98765 41007",
                        LocalDate.of(2006, 12, 5), LocalDate.of(2024, 6, 8),
                        marks(84, 79, 88, 82, 86)),
                student("STU-1008", "Dev", "Kapoor", "dev.kapoor@academy.edu", "+91 98765 41008",
                        LocalDate.of(2005, 8, 27), LocalDate.of(2023, 8, 20),
                        marks(71, 66, 73, 70, 68))
        ));
        log.info("Seeded {} students", studentRepository.count());
    }

    private Student student(
            String code,
            String first,
            String last,
            String email,
            String phone,
            LocalDate dob,
            LocalDate enrolled,
            List<SubjectMark> marks
    ) {
        Student student = Student.builder()
                .studentCode(code)
                .firstName(first)
                .lastName(last)
                .email(email)
                .phone(phone)
                .dateOfBirth(dob)
                .enrollmentDate(enrolled)
                .build();
        student.replaceSubjectMarks(marks);
        return student;
    }

    private List<SubjectMark> marks(int math, int science, int english, int history, int computer) {
        return List.of(
                mark("Mathematics", math),
                mark("Science", science),
                mark("English", english),
                mark("History", history),
                mark("Computer Science", computer)
        );
    }

    private SubjectMark mark(String subject, int obtained) {
        return SubjectMark.builder()
                .subjectName(subject)
                .marksObtained(obtained)
                .maxMarks(100)
                .build();
    }
}
