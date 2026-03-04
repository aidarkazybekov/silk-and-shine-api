package com.silkandshine.base.dto;

import com.silkandshine.base.entity.DateAudit;

import org.mapstruct.MappingTarget;
import org.springframework.data.domain.Page;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public interface BaseMapper<Entity extends DateAudit, Request, Response> {
    /**
     * Generates entity from request.
     *
     * @param request
     * @return
     */
    Entity toEntity(Request request);

    /**
     * Generates response from entity.
     *
     * @param entity
     * @return
     */
    Response toResponse(Entity entity);

    /**
     * Updates entity from request.
     *
     * @param entity
     * @param updateRequest
     */
    void updateEntity(@MappingTarget Entity entity, Request updateRequest);


    /**
     * Generates response list from entity list.
     *
     * @param list
     * @return
     */
    default List<Response> toResponseList(List<Entity> entities) {
        if (entities == null) {
            return Collections.emptyList();
        }
        return entities.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    /**
     * Generates response set from entity set.
     *
     * @param set
     * @return
     */
    default Set<Response> toResponseSet(Set<Entity> set) {
        if (set == null) {
            return Collections.emptySet();
        }
        return set.stream()
                .map(this::toResponse)
                .collect(Collectors.toSet());
    }

    /**
     * Generates response page from entity page.
     *
     * @param page
     * @return
     */
    default Page<Response> toResponsePage(Page<Entity> page) {
        if (page == null) {
            return Page.empty();
        }
        return page.map(this::toResponse);
    }

}
