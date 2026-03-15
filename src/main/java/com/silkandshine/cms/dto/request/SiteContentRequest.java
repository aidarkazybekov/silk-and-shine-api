package com.silkandshine.cms.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SiteContentRequest {

    @NotBlank(message = "Content value is required")
    @Size(max = 5000, message = "Content value must not exceed 5000 characters")
    private String contentValue;

    @Size(max = 20, message = "Value type must not exceed 20 characters")
    private String valueType;
}
