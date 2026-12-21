package com.silkandshine.auth;

import com.silkandshine.auth.dto.request.LoginRequest;
import com.silkandshine.auth.repository.AdminUserRepository;
import com.silkandshine.auth.service.AuthService;
import com.silkandshine.auth.service.FirstAdminInitializer;
import org.flywaydb.core.Flyway;
import org.flywaydb.core.api.exception.FlywayValidateException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import javax.sql.DataSource;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest(properties = "app.admin.password=")
@ActiveProfiles("test")
@Transactional
class FirstAdminTests {

    private final String password = UUID.randomUUID().toString();

    @Autowired AdminUserRepository admins;
    @Autowired PasswordEncoder encoder;
    @Autowired AuthService auth;
    @Autowired DataSource dataSource;

    @Test
    void freshDatabaseHasNoAdminUntilPasswordIsConfigured() {
        assertThat(admins.count()).isZero();
    }

    @Test
    void createsAdminFromConfigurationWhoMustChangePassword() {
        initializer("owner", password).run(null);

        var login = auth.login(new LoginRequest("owner", password));
        assertThat(login.getAccessToken()).isNotBlank();
        assertThat(login.isPasswordChangeRequired()).isTrue();
    }

    @Test
    void keepsExistingAdminOnNextStart() {
        initializer("owner", password).run(null);
        initializer("second", UUID.randomUUID().toString()).run(null);

        assertThat(admins.count()).isEqualTo(1);
        assertThat(auth.login(new LoginRequest("owner", password)).getAccessToken()).isNotBlank();
    }

    @Test
    void rejectsShortPassword() {
        assertThatThrownBy(() -> initializer("owner", "short").run(null))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("ADMIN_PASSWORD")
                .hasMessageNotContaining("short");
        assertThat(admins.count()).isZero();
    }

    @Test
    @Transactional(propagation = Propagation.NOT_SUPPORTED) // Flyway uses its own connection
    void upgradeRemovesOnlyTheUnchangedDefaultAdmin() {
        String schema = "upgrade_test";
        flyway(schema, "6").migrate();
        JdbcTemplate jdbc = new JdbcTemplate(dataSource);
        String insert = "INSERT INTO " + schema + ".admin_users "
                + "(username, password_hash, updated_at, password_change_required) VALUES (?, 'x', NOW(), ?)";
        jdbc.update("DELETE FROM " + schema + ".admin_users");
        jdbc.update(insert, "admin", true);
        jdbc.update(insert, "owner", true);

        // A database migrated with the old V1 has another checksum and needs one repair.
        jdbc.update("UPDATE " + schema + ".flyway_schema_history SET checksum = 0 WHERE version = '1'");
        Flyway latest = flyway(schema, "latest");
        assertThatThrownBy(latest::migrate).isInstanceOf(FlywayValidateException.class);
        latest.repair();
        latest.migrate();

        assertThat(jdbc.queryForList("SELECT username FROM " + schema + ".admin_users", String.class))
                .containsExactly("owner");
    }

    private FirstAdminInitializer initializer(String username, String rawPassword) {
        return new FirstAdminInitializer(admins, encoder, username, rawPassword, "owner@example.com");
    }

    private Flyway flyway(String schema, String target) {
        return Flyway.configure()
                .dataSource(dataSource)
                .schemas(schema)
                .locations("classpath:db/migration")
                .target(target)
                .load();
    }
}
