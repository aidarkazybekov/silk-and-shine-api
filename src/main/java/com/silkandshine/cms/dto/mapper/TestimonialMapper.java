package com.silkandshine.cms.dto.mapper;

import com.silkandshine.base.dto.BaseMapper;
import com.silkandshine.cms.dto.request.TestimonialRequest;
import com.silkandshine.cms.dto.response.TestimonialResponse;
import com.silkandshine.cms.entity.Testimonial;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TestimonialMapper extends BaseMapper<Testimonial, TestimonialRequest, TestimonialResponse> {

    @Override
    Testimonial toEntity(TestimonialRequest request);

    @Override
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(@MappingTarget Testimonial entity, TestimonialRequest request);
}
