package com.silkandshine.base.service;

import com.silkandshine.base.entity.DateAudit;
import com.silkandshine.base.model.BaseMapper;
import com.silkandshine.base.repository.BaseRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@RequiredArgsConstructor
public abstract class BaseService <Entity extends DateAudit, Request, Response>{

    protected final BaseRepository<Entity> repository;
    protected final BaseMapper<Entity, Request, Response> mapper;

    public Response create(Request request) {
        Entity entity = mapper.toEntity(request);
        Entity saved = repository.save(entity);
        return mapper.toResponse(saved);
    }

    public Response getById(Long id) {
        Entity entity = findEntityById(id);
        return mapper.toResponse(entity);
    }

    public List<Response> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public Page<Response> getAll(Pageable pageable) {
        return repository.findAll(pageable)
                .map(mapper::toResponse);
    }

    public Response update(Long id, Request request) {
        Entity entity = findEntityById(id);
        mapper.updateEntity(entity, request);
        Entity saved = repository.save(entity);
        return mapper.toResponse(saved);
    }

    public void delete(Long id) {
        Entity entity = findEntityById(id);
        repository.delete(entity);
    }

    protected Entity findEntityById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Entity not found with id: " + id
                ));
    }
}

