package com.studentdemo.service;

import com.studentdemo.domain.entity.Student;
import com.studentdemo.dto.request.StudentRequest;
import com.studentdemo.dto.request.SubjectMarkRequest;
import com.studentdemo.dto.response.PageResponse;
import com.studentdemo.dto.response.StudentResponse;
import com.studentdemo.exception.BusinessValidationException;
import com.studentdemo.exception.ConflictException;
import com.studentdemo.exception.ResourceNotFoundException;
import com.studentdemo.mapper.StudentMapper;
import com.studentdemo.repository.StudentRepository;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public PageResponse<StudentResponse> search(String query, Pageable pageable) {
        String normalized = query == null ? "" : query.trim();
        Page<Student> page = studentRepository.search(normalized, pageable);
        List<StudentResponse> content = page.getContent().stream()
                .map(studentMapper::toResponse)
                .toList();
        return PageResponse.<StudentResponse>builder()
                .content(content)
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .first(page.isFirst())
                .last(page.isLast())
                .build();
    }

    public StudentResponse getById(Long id) {
        return studentMapper.toResponse(findWithMarks(id));
    }

    @Transactional
    public StudentResponse create(StudentRequest request) {
        validateSubjectMarks(request.getSubjectMarks());
        assertUniqueOnCreate(request);
        Student saved = studentRepository.save(studentMapper.toEntity(request));
        return studentMapper.toResponse(saved);
    }

    @Transactional
    public StudentResponse update(Long id, StudentRequest request) {
        validateSubjectMarks(request.getSubjectMarks());
        Student existing = findWithMarks(id);
        assertUniqueOnUpdate(id, request);
        studentMapper.updateEntity(existing, request);
        return studentMapper.toResponse(existing);
    }

    @Transactional
    public void delete(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
    }

    private Student findWithMarks(Long id) {
        return studentRepository.findByIdWithMarks(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    private void assertUniqueOnCreate(StudentRequest request) {
        if (studentRepository.existsByStudentCodeIgnoreCase(request.getStudentCode())) {
            throw new ConflictException("Student code already exists: " + request.getStudentCode());
        }
        if (studentRepository.existsByEmailIgnoreCase(request.getEmail())) {
            throw new ConflictException("Email already exists: " + request.getEmail());
        }
    }

    private void assertUniqueOnUpdate(Long id, StudentRequest request) {
        if (studentRepository.existsByStudentCodeIgnoreCaseAndIdNot(request.getStudentCode(), id)) {
            throw new ConflictException("Student code already exists: " + request.getStudentCode());
        }
        if (studentRepository.existsByEmailIgnoreCaseAndIdNot(request.getEmail(), id)) {
            throw new ConflictException("Email already exists: " + request.getEmail());
        }
    }

    private void validateSubjectMarks(List<SubjectMarkRequest> marks) {
        if (marks == null || marks.isEmpty()) {
            return;
        }
        Set<String> subjects = new HashSet<>();
        for (SubjectMarkRequest mark : marks) {
            String key = mark.getSubjectName().trim().toLowerCase(Locale.ROOT);
            if (!subjects.add(key)) {
                throw new BusinessValidationException("Duplicate subject: " + mark.getSubjectName());
            }
            if (mark.getMarksObtained() > mark.getMaxMarks()) {
                throw new BusinessValidationException(
                        "Marks obtained cannot exceed max marks for subject: " + mark.getSubjectName()
                );
            }
        }
    }
}
