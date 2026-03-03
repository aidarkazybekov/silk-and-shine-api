package com.silkandshine.base.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;


@Getter
@Setter

@MappedSuperclass // @MappedSuperclass — tells JPA this isn't a table itself, but any entity that extends it inherits its fields and mappings. No base_entity table gets created.
public abstract class BaseEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, updatable = false)
    private Long id;
}
