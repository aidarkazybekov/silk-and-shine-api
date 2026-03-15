package com.silkandshine.cms.entity;

import com.silkandshine.base.entity.DateAudit;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "testimonials")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Testimonial extends DateAudit {

    @Column(name = "author_name", nullable = false, length = 100)
    private String authorName;

    @Column(name = "author_location", length = 200)
    private String authorLocation;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String text;

    @Builder.Default
    private Integer rating = 5;

    @Builder.Default
    private Boolean active = true;

    @Column(name = "sort_order")
    @Builder.Default
    private Integer sortOrder = 0;
}
