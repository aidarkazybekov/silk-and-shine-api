package com.silkandshine.cms.entity;

import com.silkandshine.base.entity.DateAudit;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.*;

@Entity
@Table(name = "site_contents", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"section", "content_key"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SiteContent extends DateAudit {

    @Column(nullable = false, length = 50)
    private String section;

    @Column(name = "content_key", nullable = false, length = 100)
    private String contentKey;

    @Column(name = "content_value", columnDefinition = "TEXT")
    private String contentValue;

    @Column(name = "value_type", nullable = false, length = 20)
    @Builder.Default
    private String valueType = "text";
}
