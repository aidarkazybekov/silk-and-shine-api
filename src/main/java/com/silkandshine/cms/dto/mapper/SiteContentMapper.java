package com.silkandshine.cms.dto.mapper;

import com.silkandshine.cms.dto.response.SiteContentResponse;
import com.silkandshine.cms.entity.SiteContent;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SiteContentMapper {

    SiteContentResponse toResponse(SiteContent entity);

    List<SiteContentResponse> toResponseList(List<SiteContent> entities);
}
