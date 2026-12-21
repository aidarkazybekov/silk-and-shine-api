package com.silkandshine.auth.service;

import com.silkandshine.auth.entity.AdminUser;
import com.silkandshine.auth.repository.AdminUserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class FirstAdminInitializer implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(FirstAdminInitializer.class);
    private static final int MIN_PASSWORD_LENGTH = 12;

    private final AdminUserRepository admins;
    private final PasswordEncoder passwordEncoder;
    private final String username;
    private final String password;
    private final String email;

    public FirstAdminInitializer(
            AdminUserRepository admins,
            PasswordEncoder passwordEncoder,
            @Value("${app.admin.username}") String username,
            @Value("${app.admin.password}") String password,
            @Value("${app.admin.email}") String email
    ) {
        this.admins = admins;
        this.passwordEncoder = passwordEncoder;
        this.username = username;
        this.password = password;
        this.email = email;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (admins.count() > 0) {
            return;
        }
        if (password.isBlank()) {
            log.warn("There is no admin account. Set ADMIN_PASSWORD and restart to create one.");
            return;
        }
        if (password.length() < MIN_PASSWORD_LENGTH) {
            throw new IllegalStateException(
                    "ADMIN_PASSWORD must be at least " + MIN_PASSWORD_LENGTH + " characters long.");
        }
        admins.save(AdminUser.builder()
                .username(username)
                .passwordHash(passwordEncoder.encode(password))
                .email(email)
                .passwordChangeRequired(true)
                .build());
        log.info("Created the first admin account.");
    }
}
