package com.studyhub.backend.service;

import com.studyhub.backend.entity.Tag;
import com.studyhub.backend.exception.ResourceNotFoundException;
import com.studyhub.backend.repository.TagRepository;
import com.studyhub.backend.service.dto.TagDto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class TagService {

    private final TagRepository tagRepository;

    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    public List<TagDto> getAllTags() {
        return tagRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public TagDto createTag(TagDto dto) {
        Tag tag = new Tag()
                .setName(dto.getName())
                .setColor(dto.getColor());
        tag = tagRepository.save(tag);
        return toDto(tag);
    }

    public TagDto updateTag(UUID tagId, TagDto dto) {
        Tag tag = tagRepository.findById(tagId)
                .orElseThrow(() -> new ResourceNotFoundException("Tag not found"));

        if (dto.getName() != null) {
            tag.setName(dto.getName());
        }
        if (dto.getColor() != null) {
            tag.setColor(dto.getColor());
        }

        tag = tagRepository.save(tag);
        return toDto(tag);
    }

    public void deleteTag(UUID tagId) {
        Tag tag = tagRepository.findById(tagId)
                .orElseThrow(() -> new ResourceNotFoundException("Tag not found"));
        tagRepository.delete(tag);
    }

    private TagDto toDto(Tag tag) {
        return new TagDto()
                .setId(tag.getId())
                .setName(tag.getName())
                .setColor(tag.getColor());
    }
}
