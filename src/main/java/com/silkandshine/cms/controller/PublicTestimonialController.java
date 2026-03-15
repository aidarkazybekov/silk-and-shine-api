package com.silkandshine.cms.controller;

import com.silkandshine.base.dto.BaseResponse;
import com.silkandshine.cms.dto.TestimonialResponse;
import com.silkandshine.cms.service.TestimonialService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/testimonials")
@RequiredArgsConstructor
public class PublicTestimonialController {

    private final TestimonialService service;

    @GetMapping
    public ResponseEntity<BaseResponse<List<TestimonialResponse>>> getActiveTestimonials() {
        List<TestimonialResponse> testimonials = service.getActiveTestimonials();
        return ResponseEntity.ok(BaseResponse.ok(testimonials));
    }
}
