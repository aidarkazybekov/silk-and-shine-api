package com.silkandshine.base.model;

import com.silkandshine.base.entity.DateAudit;

public interface BaseMapper<Entity extends DateAudit, Request, Response> {

    Entity toEntity(Request request);

    Response toResponse(Entity entity);

    void updateEntity(Entity entity, Request request);
}
