package com.silkandshine.cms.controller;

import com.silkandshine.base.dto.BaseResponse;
import com.silkandshine.cms.dto.ServiceItemResponse;
import com.silkandshine.cms.service.ServiceItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/services")
@RequiredArgsConstructor
public class PublicServiceController {
    private final ServiceItemService service;

    @GetMapping
    public ResponseEntity<BaseResponse<List<ServiceItemResponse>>> getActiveServices() {
        List<ServiceItemResponse> services = service.getActiveServices();
        return ResponseEntity.ok(BaseResponse.ok(services));
    }
}
