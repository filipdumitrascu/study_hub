package com.studyhub.backend.service;

import com.studyhub.backend.entity.Subject;
import com.studyhub.backend.entity.User;
import com.studyhub.backend.exception.ResourceNotFoundException;
import com.studyhub.backend.repository.SubjectRepository;
import com.studyhub.backend.repository.UserRepository;
import com.studyhub.backend.service.dto.CreateSubjectDto;
import com.studyhub.backend.service.dto.SubjectResponseDto;
import com.studyhub.backend.service.dto.UpdateSubjectDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class SubjectService {
    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private UserRepository userRepository;

    public Page<SubjectResponseDto> getSubjectsForUser(UUID userId, String search, Pageable pageable) {
        Page<Subject> subjects;
        if (search != null && !search.isBlank()) {
            subjects = subjectRepository.findByUserIdAndSearch(userId, search, pageable);
        } else {
            subjects = subjectRepository.findByUserId(userId, pageable);
        }
        return subjects.map(this::toResponseDto);
    }

    public SubjectResponseDto getSubjectById(UUID subjectId, UUID userId) {
        Subject subject = subjectRepository.findByIdAndUserId(subjectId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found"));
        return toResponseDto(subject);
    }

    public SubjectResponseDto createSubject(CreateSubjectDto dto, UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Subject subject = new Subject();
        subject.setName(dto.getName());
        subject.setDescription(dto.getDescription());
        subject.setSemester(dto.getSemester());

        subject = subjectRepository.save(subject);

        user.getSubjects().add(subject);
        userRepository.save(user);

        return toResponseDto(subject);
    }

    public SubjectResponseDto updateSubject(UUID subjectId, UpdateSubjectDto dto, UUID userId) {
        Subject subject = subjectRepository.findByIdAndUserId(subjectId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found"));

        if (dto.getName() != null) {
            subject.setName(dto.getName());
        }
        if (dto.getDescription() != null) {
            subject.setDescription(dto.getDescription());
        }
        if (dto.getSemester() != null) {
            subject.setSemester(dto.getSemester());
        }

        subject = subjectRepository.save(subject);
        return toResponseDto(subject);
    }

    public void deleteSubject(UUID subjectId, UUID userId) {
        Subject subject = subjectRepository.findByIdAndUserId(subjectId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found"));

        // Remove from all users' subject lists before deleting
        for (User u : subject.getUsers()) {
            u.getSubjects().remove(subject);
        }
        subjectRepository.delete(subject);
    }

    private SubjectResponseDto toResponseDto(Subject subject) {
        SubjectResponseDto dto = new SubjectResponseDto();
        dto.setId(subject.getId());
        dto.setName(subject.getName());
        dto.setDescription(subject.getDescription());
        dto.setSemester(subject.getSemester());
        dto.setCreatedAt(subject.getCreatedAt());
        dto.setTaskCount(subject.getTasks() != null ? subject.getTasks().size() : 0);
        return dto;
    }
}
