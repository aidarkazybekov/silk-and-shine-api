package com.silkandshine.contact.controller;

import com.silkandshine.base.controller.BaseController;
import com.silkandshine.base.dto.BaseResponse;
import com.silkandshine.contact.dto.AdminNotesRequest;
import com.silkandshine.contact.dto.ContactRequest;
import com.silkandshine.contact.dto.ContactResponse;
import com.silkandshine.contact.entity.Contact;
import com.silkandshine.contact.entity.ContactStatus;
import com.silkandshine.contact.service.ContactService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contacts")
public class ContactController extends BaseController<Contact, ContactRequest, ContactResponse> {

    private final ContactService service;

    public ContactController(ContactService service) {
        super(service);
        this.service = service;
    }

    @PostMapping("/form")
    public ResponseEntity<BaseResponse<ContactResponse>> submitForm(
            @Valid @RequestBody ContactRequest request
    ) {
        ContactResponse response = service.create(request);
        return ResponseEntity.ok(BaseResponse.ok(response, "Form submitted successfully!"));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<BaseResponse<ContactResponse>> updateStatus(
            @PathVariable Long id,
            @RequestParam ContactStatus status) {
        ContactResponse response = service.updateStatus(id, status);
        return ResponseEntity.ok(BaseResponse.ok(response, "Status updated"));
    }

    @PatchMapping("/{id}/notes")
    public ResponseEntity<BaseResponse<ContactResponse>> addNotes(
            @PathVariable Long id,
            @RequestBody AdminNotesRequest request) {
        ContactResponse response = service.addAdminNotes(id, request.notes());
        return ResponseEntity.ok(BaseResponse.ok(response, "Notes updated"));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<BaseResponse<List<ContactResponse>>> getByStatus(
            @PathVariable ContactStatus status) {
        List<ContactResponse> response = service.getByStatus(status);
        return ResponseEntity.ok(BaseResponse.ok(response));
    }
}
