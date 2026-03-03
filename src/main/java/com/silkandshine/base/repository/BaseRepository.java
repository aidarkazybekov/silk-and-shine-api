package com.silkandshine.base.repository;

import com.silkandshine.base.entity.BaseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.NoRepositoryBean;

@NoRepositoryBean // @NoRepositoryBean — tells Spring not to create an instance of this interface. It's a base only. Spring will only instantiate concrete sub-interfaces like ContactRepository extends BaseRepository<ContactSubmission>.
public interface BaseRepository<Entity extends BaseEntity> extends JpaRepository<Entity, Long>, JpaSpecificationExecutor<Entity> {
    /**
     * JpaRepository<Entity, Long> — gives you all standard CRUD out of the box:
     * save(), findById(), findAll(), deleteById(), count(), etc. The Long is the ID type, matching BaseEntity.
     *
     * JpaSpecificationExecutor<Entity> — adds dynamic query support.
     * Lets you build filters at runtime using the Specification pattern.
     * This will be useful later when the admin panel needs to filter contacts by status,
     * search services by name, or filter page views by date range — without writing a custom query for every combination.
     */
}
