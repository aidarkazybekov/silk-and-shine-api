package com.silkandshine.cms.service;

import com.silkandshine.base.service.BaseService;
import com.silkandshine.cms.dto.mapper.ServiceItemMapper;
import com.silkandshine.cms.dto.request.ServiceItemRequest;
import com.silkandshine.cms.dto.response.ServiceItemResponse;
import com.silkandshine.cms.entity.ServiceItem;
import com.silkandshine.cms.repository.ServiceItemRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceItemService extends BaseService<ServiceItem, ServiceItemRequest, ServiceItemResponse> {

    private final ServiceItemRepository repository;
    private final ServiceItemMapper mapper;

    public ServiceItemService(
            ServiceItemRepository repository,
            ServiceItemMapper mapper
    ) {
        super(repository, mapper);
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<ServiceItemResponse> getActiveServices() {
        return mapper.toResponseList(
                repository.findByActiveTrue(Sort.by("sortOrder"))
        );
    }

    @Transactional
    public void reorder(List<ReorderItem> items) {
        items.forEach(item -> {
           ServiceItem entity = findEntityById(item.id());
           entity.setSortOrder(item.sortOrder());
           repository.save(entity);
        });
    }

    public record ReorderItem(Long id, Integer sortOrder) {}
}
