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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class TaskService {
    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TagRepository tagRepository;

    @Autowired
    private EmailService emailService;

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

        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setDeadline(dto.getDeadline());
        task.setPriority(dto.getPriority());
        task.setSubject(subject);
        task.setUser(user);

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
            Tag tag = tagRepository.findByName(name).orElse(null);
            if (tag == null) {
                Tag newTag = new Tag();
                newTag.setName(name);
                tag = tagRepository.save(newTag);
            }
            tags.add(tag);
        }
        return tags;
    }

    private TaskResponseDto toResponseDto(Task task) {
        List<TagDto> tagDtos = new ArrayList<>();
        if (task.getTags() != null) {
            for (Tag tag : task.getTags()) {
                TagDto tagDto = new TagDto();
                tagDto.setId(tag.getId());
                tagDto.setName(tag.getName());
                tagDto.setColor(tag.getColor());
                tagDtos.add(tagDto);
            }
        }

        TaskResponseDto dto = new TaskResponseDto();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setDeadline(task.getDeadline());
        dto.setCompleted(task.isCompleted());
        dto.setPriority(task.getPriority());
        dto.setCreatedAt(task.getCreatedAt());
        dto.setSubjectId(task.getSubject().getId());
        dto.setSubjectName(task.getSubject().getName());
        dto.setTags(tagDtos);
        return dto;
    }
}
