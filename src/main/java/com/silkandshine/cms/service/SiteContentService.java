package com.silkandshine.cms.service;

import com.silkandshine.cms.dto.mapper.SiteContentMapper;
import com.silkandshine.cms.dto.request.SiteContentRequest;
import com.silkandshine.cms.dto.response.SiteContentResponse;
import com.silkandshine.cms.entity.SiteContent;
import com.silkandshine.cms.repository.SiteContentRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SiteContentService {

    private final SiteContentRepository repository;
    private final SiteContentMapper mapper;

    public List<SiteContentResponse> getBySection(String section) {
        return mapper.toResponseList(repository.findBySection(section));
    }

    public Map<String, List<SiteContentResponse>> getAll() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .collect(Collectors.groupingBy(SiteContentResponse::getSection));
    }

    @Transactional
    public SiteContentResponse update(Long id, SiteContentRequest request) {
        SiteContent content = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Content not found with id: " + id));

        content.setContentValue(request.getContentValue());
        if (request.getValueType() != null) {
            content.setValueType(request.getValueType());
        }

        return mapper.toResponse(repository.save(content));
    }
}
