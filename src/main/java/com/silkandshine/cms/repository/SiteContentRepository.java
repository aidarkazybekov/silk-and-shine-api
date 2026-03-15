package com.silkandshine.cms.repository;

import com.silkandshine.cms.entity.SiteContent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SiteContentRepository extends JpaRepository<SiteContent, Long> {

    List<SiteContent> findBySection(String section);

    Optional<SiteContent> findBySectionAndContentKey(String section, String contentKey);
}
