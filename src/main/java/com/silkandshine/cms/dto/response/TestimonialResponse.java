package com.silkandshine.cms.dto.response;

import lombok.*;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestimonialResponse {
    private Long id;
    private String authorName;
    private String authorLocation;
    private String text;
    private Integer rating;
    private Boolean active;
    private Integer sortOrder;
    private Instant createdAt;
    private Instant updatedAt;
}
