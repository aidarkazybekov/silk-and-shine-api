package com.silkandshine.cms.controller;

import com.silkandshine.base.controller.BaseController;
import com.silkandshine.base.dto.BaseResponse;
import com.silkandshine.cms.dto.request.TestimonialRequest;
import com.silkandshine.cms.dto.response.TestimonialResponse;
import com.silkandshine.cms.entity.Testimonial;
import com.silkandshine.cms.service.TestimonialService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/admin/testimonials")
public class TestimonialController extends BaseController<Testimonial, TestimonialRequest, TestimonialResponse> {

    private final TestimonialService service;

    public TestimonialController(TestimonialService service) {
        super(service);
        this.service = service;
    }

    @GetMapping("/public")
    public ResponseEntity<BaseResponse<List<TestimonialResponse>>> getActiveTestimonials() {
        List<TestimonialResponse> testimonials = service.getActiveTestimonials();
        return ResponseEntity.ok(BaseResponse.ok(testimonials));
    }
}
