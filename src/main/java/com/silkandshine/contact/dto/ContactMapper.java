package com.silkandshine.contact.dto;

import com.silkandshine.base.dto.BaseMapper;
import com.silkandshine.contact.entity.Contact;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ContactMapper extends BaseMapper<Contact, ContactRequest, ContactResponse> {

    @Mapping(target = "status", ignore = true)
    @Mapping(target = "adminNotes", ignore = true)
    Contact toEntity(ContactRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "adminNotes", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(@MappingTarget Contact entity, ContactRequest request);
}

