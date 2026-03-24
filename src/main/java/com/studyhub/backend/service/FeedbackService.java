package com.studyhub.backend.service;

import com.studyhub.backend.entity.Feedback;
import com.studyhub.backend.entity.User;
import com.studyhub.backend.exception.ResourceNotFoundException;
import com.studyhub.backend.repository.FeedbackRepository;
import com.studyhub.backend.repository.UserRepository;
import com.studyhub.backend.service.dto.CreateFeedbackDto;
import com.studyhub.backend.service.dto.FeedbackResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;
    private final UserRepository userRepository;
    private final EmailService emailService;

    public FeedbackService(FeedbackRepository feedbackRepository, UserRepository userRepository,
                           EmailService emailService) {
        this.feedbackRepository = feedbackRepository;
        this.userRepository = userRepository;
        this.emailService = emailService;
    }

    public FeedbackResponseDto createFeedback(CreateFeedbackDto dto, UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Feedback feedback = new Feedback()
                .setRating(dto.getRating())
                .setCategory(dto.getCategory())
                .setAnonymous(dto.isAnonymous())
                .setMessage(dto.getMessage())
                .setUser(user);

        feedback = feedbackRepository.save(feedback);

        // Send confirmation email
        emailService.sendFeedbackReceivedEmail(user.getEmail(), user.getUsername());

        return toResponseDto(feedback);
    }

    public Page<FeedbackResponseDto> getAllFeedback(Pageable pageable) {
        return feedbackRepository.findAll(pageable).map(this::toResponseDto);
    }

    private FeedbackResponseDto toResponseDto(Feedback feedback) {
        return new FeedbackResponseDto()
                .setId(feedback.getId())
                .setRating(feedback.getRating())
                .setCategory(feedback.getCategory())
                .setAnonymous(feedback.isAnonymous())
                .setMessage(feedback.getMessage())
                .setCreatedAt(feedback.getCreatedAt())
                .setUsername(feedback.isAnonymous() ? "Anonymous" : feedback.getUser().getUsername());
    }
}
