package com.silkandshine.cms.controller;

import com.silkandshine.base.dto.BaseResponse;
import com.silkandshine.cms.dto.request.SiteContentRequest;
import com.silkandshine.cms.dto.response.SiteContentResponse;
import com.silkandshine.cms.service.SiteContentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin/content")
@RequiredArgsConstructor
public class SiteContentController {

    private final SiteContentService service;

    @GetMapping("/public/{section}")
    public ResponseEntity<BaseResponse<List<SiteContentResponse>>> getBySection(
            @PathVariable String section) {
        return ResponseEntity.ok(BaseResponse.ok(service.getBySection(section)));
    }

    @GetMapping
    public ResponseEntity<BaseResponse<Map<String, List<SiteContentResponse>>>> getAll() {
        return ResponseEntity.ok(BaseResponse.ok(service.getAll()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<SiteContentResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody SiteContentRequest request) {
        return ResponseEntity.ok(BaseResponse.ok(service.update(id, request), "Content updated successfully"));
    }
}
