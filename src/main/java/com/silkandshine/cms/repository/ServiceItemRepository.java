package com.silkandshine.cms.repository;

import com.silkandshine.base.repository.BaseRepository;
import com.silkandshine.cms.entity.ServiceItem;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServiceItemRepository extends BaseRepository<ServiceItem> {
    List<ServiceItem> findByActiveTrue(Sort sort);
}
