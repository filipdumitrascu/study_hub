package com.studyhub.backend.service;

import com.studyhub.backend.entity.User;
import com.studyhub.backend.entity.UserProfile;
import com.studyhub.backend.exception.ResourceNotFoundException;
import com.studyhub.backend.repository.UserProfileRepository;
import com.studyhub.backend.repository.UserRepository;
import com.studyhub.backend.service.dto.UpdateUserProfileDto;
import com.studyhub.backend.service.dto.UserProfileDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class UserProfileService {

    @Autowired
    private UserProfileRepository userProfileRepository;

    @Autowired
    private UserRepository userRepository;

    public UserProfileDto getProfile(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        UserProfile profile = userProfileRepository.findByUserId(userId).orElse(null);

        UserProfileDto dto = new UserProfileDto();
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());

        if (profile != null) {
            dto.setId(profile.getId());
            dto.setBio(profile.getBio());
            dto.setAvatarUrl(profile.getAvatarUrl());
            dto.setUniversity(profile.getUniversity());
            dto.setYear(profile.getYear());
        }
        return dto;
    }

    public UserProfileDto updateProfile(UUID userId, UpdateUserProfileDto dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        UserProfile profile = userProfileRepository.findByUserId(userId).orElse(null);
        if (profile == null) {
            profile = new UserProfile();
            profile.setUser(user);
        }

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

        UserProfileDto response = new UserProfileDto();
        response.setId(profile.getId());
        response.setBio(profile.getBio());
        response.setAvatarUrl(profile.getAvatarUrl());
        response.setUniversity(profile.getUniversity());
        response.setYear(profile.getYear());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        return response;
    }
}
