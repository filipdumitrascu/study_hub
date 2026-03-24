package com.studyhub.backend.service;

import com.studyhub.backend.entity.Subject;
import com.studyhub.backend.entity.Tag;
import com.studyhub.backend.entity.Task;
import com.studyhub.backend.entity.User;
import com.studyhub.backend.exception.ResourceNotFoundException;
import com.studyhub.backend.repository.SubjectRepository;
import com.studyhub.backend.repository.TagRepository;
import com.studyhub.backend.repository.TaskRepository;
import com.studyhub.backend.repository.UserRepository;
import com.studyhub.backend.service.dto.CreateTaskDto;
import com.studyhub.backend.service.dto.TagDto;
import com.studyhub.backend.service.dto.TaskResponseDto;
import com.studyhub.backend.service.dto.UpdateTaskDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class TaskService {

    private final TaskRepository taskRepository;
    private final SubjectRepository subjectRepository;
    private final UserRepository userRepository;
    private final TagRepository tagRepository;
    private final EmailService emailService;

    public TaskService(TaskRepository taskRepository, SubjectRepository subjectRepository,
                       UserRepository userRepository, TagRepository tagRepository,
                       EmailService emailService) {
        this.taskRepository = taskRepository;
        this.subjectRepository = subjectRepository;
        this.userRepository = userRepository;
        this.tagRepository = tagRepository;
        this.emailService = emailService;
    }

    public Page<TaskResponseDto> getTasksForUser(UUID userId, UUID subjectId, String search, Pageable pageable) {
        Page<Task> tasks;
        if (search != null && !search.isBlank()) {
            tasks = taskRepository.findByUserIdAndSearch(userId, search, pageable);
        } else if (subjectId != null) {
            tasks = taskRepository.findByUserIdAndSubjectId(userId, subjectId, pageable);
        } else {
            tasks = taskRepository.findByUserId(userId, pageable);
        }
        return tasks.map(this::toResponseDto);
    }

    public TaskResponseDto getTaskById(UUID taskId, UUID userId) {
        Task task = taskRepository.findByIdAndUserId(taskId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        return toResponseDto(task);
    }

    public TaskResponseDto createTask(CreateTaskDto dto, UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Subject subject = subjectRepository.findByIdAndUserId(dto.getSubjectId(), userId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found"));

        Task task = new Task()
                .setTitle(dto.getTitle())
                .setDescription(dto.getDescription())
                .setDeadline(dto.getDeadline())
                .setPriority(dto.getPriority())
                .setSubject(subject)
                .setUser(user);

        if (dto.getTagNames() != null && !dto.getTagNames().isEmpty()) {
            task.setTags(resolveTags(dto.getTagNames()));
        }

        task = taskRepository.save(task);
        return toResponseDto(task);
    }

    public TaskResponseDto updateTask(UUID taskId, UpdateTaskDto dto, UUID userId) {
        Task task = taskRepository.findByIdAndUserId(taskId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        boolean wasCompleted = task.isCompleted();

        if (dto.getTitle() != null) {
            task.setTitle(dto.getTitle());
        }
        if (dto.getDescription() != null) {
            task.setDescription(dto.getDescription());
        }
        if (dto.getDeadline() != null) {
            task.setDeadline(dto.getDeadline());
        }
        if (dto.getCompleted() != null) {
            task.setCompleted(dto.getCompleted());
        }
        if (dto.getPriority() != null) {
            task.setPriority(dto.getPriority());
        }
        if (dto.getTagNames() != null) {
            task.setTags(resolveTags(dto.getTagNames()));
        }

        task = taskRepository.save(task);

        // Send email when task is marked as completed
        if (!wasCompleted && task.isCompleted()) {
            User user = task.getUser();
            emailService.sendTaskCompletedEmail(
                    user.getEmail(),
                    user.getUsername(),
                    task.getTitle(),
                    task.getSubject().getName()
            );
        }

        return toResponseDto(task);
    }

    public void deleteTask(UUID taskId, UUID userId) {
        Task task = taskRepository.findByIdAndUserId(taskId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        taskRepository.delete(task);
    }

    private List<Tag> resolveTags(List<String> tagNames) {
        List<Tag> tags = new ArrayList<>();
        for (String name : tagNames) {
            Tag tag = tagRepository.findByName(name)
                    .orElseGet(() -> tagRepository.save(new Tag().setName(name)));
            tags.add(tag);
        }
        return tags;
    }

    private TaskResponseDto toResponseDto(Task task) {
        List<TagDto> tagDtos = task.getTags() != null
                ? task.getTags().stream()
                .map(tag -> new TagDto().setId(tag.getId()).setName(tag.getName()).setColor(tag.getColor()))
                .collect(Collectors.toList())
                : new ArrayList<>();

        return new TaskResponseDto()
                .setId(task.getId())
                .setTitle(task.getTitle())
                .setDescription(task.getDescription())
                .setDeadline(task.getDeadline())
                .setCompleted(task.isCompleted())
                .setPriority(task.getPriority())
                .setCreatedAt(task.getCreatedAt())
                .setSubjectId(task.getSubject().getId())
                .setSubjectName(task.getSubject().getName())
                .setTags(tagDtos);
    }
}
