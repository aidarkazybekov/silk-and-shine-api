package com.silkandshine.contact.service;

import com.silkandshine.base.service.BaseService;
import com.silkandshine.contact.dto.ContactMapper;
import com.silkandshine.contact.dto.ContactRequest;
import com.silkandshine.contact.dto.ContactResponse;
import com.silkandshine.contact.entity.Contact;
import com.silkandshine.contact.entity.ContactStatus;
import com.silkandshine.contact.repository.ContactRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactService extends BaseService<Contact, ContactRequest, ContactResponse> {

    private final ContactRepository repository;
    private final ContactMapper mapper;

    public ContactService(
            ContactRepository repository,
            ContactMapper mapper
    ) {
        super(repository, mapper);
        this.repository = repository;
        this.mapper = mapper;
    }

    public ContactResponse updateStatus(final Long id, final ContactStatus status) {
        Contact contact = findEntityById(id);
        contact.setStatus(status);
        return mapper.toResponse(repository.save(contact));
    }

    public ContactResponse addAdminNotes(final Long id, final String notes) {
        Contact contact = findEntityById(id);
        contact.setAdminNotes(notes);
        return mapper.toResponse(repository.save(contact));
    }

    public List<ContactResponse> getByStatus(final ContactStatus status) {
        return mapper.toResponseList(repository.findByStatus(status));
    }

    public Page<ContactResponse> getByStatusPage(final ContactStatus status, final Pageable page) {
        return mapper.toResponsePage(repository.findByStatus(status, page));
    }
}
