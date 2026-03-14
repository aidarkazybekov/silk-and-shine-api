package com.silkandshine.auth.entity;

import com.silkandshine.base.entity.DateAudit;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "admin_users")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminUser extends DateAudit {

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Column(length = 255)
    private String email;

    @Column(name = "password_change_required", nullable = false)
    private Boolean passwordChangeRequired = false;
}
