package com.silkandshine.cms.controller;

import com.silkandshine.base.controller.BaseController;
import com.silkandshine.base.dto.BaseResponse;
import com.silkandshine.cms.dto.request.ServiceItemRequest;
import com.silkandshine.cms.dto.response.ServiceItemResponse;
import com.silkandshine.cms.entity.ServiceItem;
import com.silkandshine.cms.service.ServiceItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/services")
public class ServiceItemController extends BaseController<ServiceItem, ServiceItemRequest, ServiceItemResponse> {

    private final ServiceItemService service;

    public ServiceItemController(ServiceItemService service) {
        super(service);
        this.service = service;
    }

    @GetMapping("/public")
    public ResponseEntity<BaseResponse<List<ServiceItemResponse>>> getActiveServices() {
        List<ServiceItemResponse> services = service.getActiveServices();
        return ResponseEntity.ok(BaseResponse.ok(services));
    }

    @PatchMapping("/reorder")
    public ResponseEntity<BaseResponse<Void>> reorder(
            @RequestBody List<ServiceItemService.ReorderItem> items) {
        service.reorder(items);
        return ResponseEntity.ok(BaseResponse.ok(null, "Services reordered successfully"));
    }
}
