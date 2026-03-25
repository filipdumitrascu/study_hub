package com.studyhub.backend.controller;

import com.studyhub.backend.entity.User;
import com.studyhub.backend.exception.ResourceNotFoundException;
import com.studyhub.backend.repository.UserRepository;
import com.studyhub.backend.service.UserProfileService;
import com.studyhub.backend.service.dto.UpdateUserProfileDto;
import com.studyhub.backend.service.dto.UserProfileDto;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/profile")
public class UserProfileController implements SecuredRestController {

    private final UserProfileService userProfileService;
    private final UserRepository userRepository;

    public UserProfileController(UserProfileService userProfileService, UserRepository userRepository) {
        this.userProfileService = userProfileService;
        this.userRepository = userRepository;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('USER') or hasAuthority('ADMIN')")
    public ResponseEntity<UserProfileDto> getProfile() {
        UUID userId = getCurrentUserId();
        return ResponseEntity.ok(userProfileService.getProfile(userId));
    }

    @PutMapping
    @PreAuthorize("hasAuthority('USER') or hasAuthority('ADMIN')")
    public ResponseEntity<UserProfileDto> updateProfile(@RequestBody UpdateUserProfileDto dto) {
        UUID userId = getCurrentUserId();
        return ResponseEntity.ok(userProfileService.updateProfile(userId, dto));
    }

    private UUID getCurrentUserId() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        User user = userRepository.findUserByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return user.getId();
    }
}
