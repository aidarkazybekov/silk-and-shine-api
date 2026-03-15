package com.silkandshine.cms.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiceItemResponse {
    private Long id;
    private String title;
    private String description;
    private BigDecimal priceMin;
    private BigDecimal priceMax;
    private Integer durationMin;
    private Integer durationMax;
    private String imageUrl;
    private Integer sortOrder;
    private Boolean active;
    private Instant createdAt;
    private Instant updatedAt;
}
