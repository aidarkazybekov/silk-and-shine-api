package com.silkandshine.contact.dto;

import com.silkandshine.contact.entity.ContactStatus;
import lombok.*;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContactResponse {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String message;
    private ContactStatus status;
    private String adminNotes;
    private Instant createdAt;
    private Instant updatedAt;

}
