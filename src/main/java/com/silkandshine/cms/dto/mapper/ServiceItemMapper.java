package com.silkandshine.cms.dto.mapper;

import com.silkandshine.base.dto.BaseMapper;
import com.silkandshine.cms.dto.request.ServiceItemRequest;
import com.silkandshine.cms.dto.response.ServiceItemResponse;
import com.silkandshine.cms.entity.ServiceItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ServiceItemMapper extends BaseMapper<ServiceItem, ServiceItemRequest, ServiceItemResponse> {

    @Override
    ServiceItem toEntity(ServiceItemRequest request);

    @Override
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(@MappingTarget ServiceItem entity, ServiceItemRequest request);
}
