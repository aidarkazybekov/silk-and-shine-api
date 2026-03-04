package com.silkandshine.contact.repository;

import com.silkandshine.base.repository.BaseRepository;
import com.silkandshine.contact.entity.Contact;
import com.silkandshine.contact.entity.ContactStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ContactRepository extends BaseRepository<Contact> {

    List<Contact> findByStatus(ContactStatus status);

    List<Contact> findByEmail(String email);

    Page<Contact> findByStatus(ContactStatus status, Pageable page);

    Page<Contact> findByEmail(String email, Pageable pageable);

}
