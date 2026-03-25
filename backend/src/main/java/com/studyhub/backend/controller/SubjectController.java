package com.studyhub.backend.controller;

import com.studyhub.backend.entity.User;
import com.studyhub.backend.exception.ResourceNotFoundException;
import com.studyhub.backend.repository.UserRepository;
import com.studyhub.backend.service.SubjectService;
import com.studyhub.backend.service.dto.CreateSubjectDto;
import com.studyhub.backend.service.dto.SubjectResponseDto;
import com.studyhub.backend.service.dto.UpdateSubjectDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/subjects")
public class SubjectController implements SecuredRestController {

    private final SubjectService subjectService;
    private final UserRepository userRepository;

    public SubjectController(SubjectService subjectService, UserRepository userRepository) {
        this.subjectService = subjectService;
        this.userRepository = userRepository;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('USER') or hasAuthority('ADMIN')")
    public ResponseEntity<Page<SubjectResponseDto>> getSubjects(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {

        UUID userId = getCurrentUserId();
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<SubjectResponseDto> subjects = subjectService.getSubjectsForUser(userId, search, pageable);
        return ResponseEntity.ok(subjects);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('USER') or hasAuthority('ADMIN')")
    public ResponseEntity<SubjectResponseDto> getSubjectById(@PathVariable UUID id) {
        UUID userId = getCurrentUserId();
        SubjectResponseDto subject = subjectService.getSubjectById(id, userId);
        return ResponseEntity.ok(subject);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('USER') or hasAuthority('ADMIN')")
    public ResponseEntity<SubjectResponseDto> createSubject(@RequestBody CreateSubjectDto dto) {
        UUID userId = getCurrentUserId();
        SubjectResponseDto created = subjectService.createSubject(dto, userId);
        return ResponseEntity.status(201).body(created);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('USER') or hasAuthority('ADMIN')")
    public ResponseEntity<SubjectResponseDto> updateSubject(@PathVariable UUID id, @RequestBody UpdateSubjectDto dto) {
        UUID userId = getCurrentUserId();
        SubjectResponseDto updated = subjectService.updateSubject(id, dto, userId);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('USER') or hasAuthority('ADMIN')")
    public ResponseEntity<Void> deleteSubject(@PathVariable UUID id) {
        UUID userId = getCurrentUserId();
        subjectService.deleteSubject(id, userId);
        return ResponseEntity.noContent().build();
    }

    private UUID getCurrentUserId() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        User user = userRepository.findUserByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return user.getId();
    }
}
