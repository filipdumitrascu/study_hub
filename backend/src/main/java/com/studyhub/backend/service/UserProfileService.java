package com.studyhub.backend.service;

import com.studyhub.backend.entity.User;
import com.studyhub.backend.entity.UserProfile;
import com.studyhub.backend.exception.ResourceNotFoundException;
import com.studyhub.backend.repository.UserProfileRepository;
import com.studyhub.backend.repository.UserRepository;
import com.studyhub.backend.service.dto.UpdateUserProfileDto;
import com.studyhub.backend.service.dto.UserProfileDto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class UserProfileService {
    private final UserProfileRepository userProfileRepository;
    private final UserRepository userRepository;

    public UserProfileService(UserProfileRepository userProfileRepository, UserRepository userRepository) {
        this.userProfileRepository = userProfileRepository;
        this.userRepository = userRepository;
    }

    public UserProfileDto getProfile(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        UserProfile profile = userProfileRepository.findByUserId(userId)
                .orElse(null);

        UserProfileDto dto = new UserProfileDto()
                .setUsername(user.getUsername())
                .setEmail(user.getEmail());

        if (profile != null) {
            dto.setId(profile.getId())
                    .setBio(profile.getBio())
                    .setAvatarUrl(profile.getAvatarUrl())
                    .setUniversity(profile.getUniversity())
                    .setYear(profile.getYear());
        }

        return dto;
    }

    public UserProfileDto updateProfile(UUID userId, UpdateUserProfileDto dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        UserProfile profile = userProfileRepository.findByUserId(userId)
                .orElseGet(() -> {
                    UserProfile newProfile = new UserProfile();
                    newProfile.setUser(user);
                    return newProfile;
                });

        if (dto.getBio() != null) {
            profile.setBio(dto.getBio());
        }

        if (dto.getAvatarUrl() != null) {
            profile.setAvatarUrl(dto.getAvatarUrl());
        }

        if (dto.getUniversity() != null) {
            profile.setUniversity(dto.getUniversity());
        }

        if (dto.getYear() != null) {
            profile.setYear(dto.getYear());
        }

        profile = userProfileRepository.save(profile);

        return new UserProfileDto()
                .setId(profile.getId())
                .setBio(profile.getBio())
                .setAvatarUrl(profile.getAvatarUrl())
                .setUniversity(profile.getUniversity())
                .setYear(profile.getYear())
                .setUsername(user.getUsername())
                .setEmail(user.getEmail());
    }
}
