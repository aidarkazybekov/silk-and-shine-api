package com.silkandshine.cms.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiceItemRequest {

    @NotBlank(message = "Title is required")
    @Size(max = 100, message = "Title must not exceed 100 characters")
    private String title;

    private String description;

    @DecimalMin(value = "0.0", message = "Minimum price cannot be negative")
    private BigDecimal priceMin;

    @DecimalMin(value = "0.0", message = "Maximum price cannot be negative")
    private BigDecimal priceMax;

    @Min(value = 0, message = "Minimum duration cannot be negative")
    private Integer durationMin;

    @Min(value = 0, message = "Maximum duration cannot be negative")
    private Integer durationMax;

    @Size(max = 500, message = "Image URL must not exceed 500 characters")
    private String imageUrl;

    private Integer sortOrder;

    private Boolean active;
}
