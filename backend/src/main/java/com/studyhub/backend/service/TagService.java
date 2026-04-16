package com.studyhub.backend.service;

import com.studyhub.backend.entity.Tag;
import com.studyhub.backend.exception.ResourceNotFoundException;
import com.studyhub.backend.repository.TagRepository;
import com.studyhub.backend.service.dto.TagDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class TagService {
    @Autowired
    private TagRepository tagRepository;

    public List<TagDto> getAllTags() {
        List<TagDto> result = new ArrayList<>();
        for (Tag tag : tagRepository.findAll()) {
            result.add(toDto(tag));
        }
        return result;
    }

    public TagDto createTag(TagDto dto) {
        Tag tag = new Tag();
        tag.setName(dto.getName());
        tag.setColor(dto.getColor());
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
        TagDto dto = new TagDto();
        dto.setId(tag.getId());
        dto.setName(tag.getName());
        dto.setColor(tag.getColor());
        return dto;
    }
}
