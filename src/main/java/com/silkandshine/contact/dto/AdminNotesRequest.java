package com.silkandshine.contact.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AdminNotesRequest(
        @NotBlank(message = "Notes are required")
        @Size(max = 2000, message = "Notes must not exceed 2000 characters")
        String notes
) {}
