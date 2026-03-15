package com.silkandshine.cms.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestimonialRequest {

    @NotBlank(message = "Author name is required")
    @Size(max = 100, message = "Author name must not exceed 100 characters")
    private String authorName;

    @Size(max = 200, message = "Location must not exceed 200 characters")
    private String authorLocation;

    @NotBlank(message = "Text is required")
    private String text;

    @Min(value = 1, message = "Rating must be between 1 and 5")
    @Max(value = 5, message = "Rating must be between 1 and 5")
    private Integer rating;

    private Boolean active;

    private Integer sortOrder;
}
