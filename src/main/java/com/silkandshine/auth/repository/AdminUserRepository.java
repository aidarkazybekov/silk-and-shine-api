package com.silkandshine.auth.repository;

import com.silkandshine.auth.entity.AdminUser;
import com.silkandshine.base.repository.BaseRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdminUserRepository extends BaseRepository<AdminUser> {

    Optional<AdminUser> findByUsername(String username);

    boolean existsByUsername(String username);
}
