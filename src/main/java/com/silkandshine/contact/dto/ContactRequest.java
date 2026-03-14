package com.silkandshine.contact.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContactRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Phone is required")
    @Size(min = 7, max = 16, message = "Phone must be between 7 and 16 numbers")
    @Pattern(regexp = "^\\+?[0-9\\s\\-()]{7,16}$", message = "Invalid phone number format")
    private String phone;

    @NotBlank(message = "Message is required")
    private String message;
}
