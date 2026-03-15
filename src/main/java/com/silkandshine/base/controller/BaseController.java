package com.silkandshine.base.controller;

import com.silkandshine.base.entity.DateAudit;
import com.silkandshine.base.dto.BaseResponse;
import com.silkandshine.base.service.BaseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
public abstract class BaseController<Entity extends DateAudit, Request, Response> {

    protected final BaseService<Entity, Request, Response> service;

    @PostMapping
    public ResponseEntity<BaseResponse<Response>> create(@Valid @RequestBody Request request) {
        Response response = service.create(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(BaseResponse.ok(response, "Created Successfully"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<Response>> getById(@PathVariable Long id) {
        Response response = service.getById(id);
        return ResponseEntity.ok(BaseResponse.ok(response));
    }

    @GetMapping
    public ResponseEntity<BaseResponse<List<Response>>> getAll() {
        List<Response> responses = service.getAll();
        return ResponseEntity.ok(BaseResponse.ok(responses));
    }

    @GetMapping("/page")
    public ResponseEntity<BaseResponse<Page<Response>>> getAllPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        size = Math.min(size, 100);
        Page<Response> responses = service.getAll(PageRequest.of(page, size));
        return ResponseEntity.ok(BaseResponse.ok(responses));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<Response>> update(@PathVariable Long id, @Valid @RequestBody Request request) {
        Response response = service.update(id, request);
        return ResponseEntity.ok(BaseResponse.ok(response, "Updated successfully"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(BaseResponse.ok(null, "Deleted successfully"));
    }
}
