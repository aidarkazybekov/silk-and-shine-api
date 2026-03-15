package com.silkandshine.cms.controller;

import com.silkandshine.base.controller.BaseController;
import com.silkandshine.cms.dto.TestimonialRequest;
import com.silkandshine.cms.dto.TestimonialResponse;
import com.silkandshine.cms.entity.Testimonial;
import com.silkandshine.cms.service.TestimonialService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/testimonials")
public class AdminTestimonialController extends BaseController<Testimonial, TestimonialRequest, TestimonialResponse> {

    public AdminTestimonialController(TestimonialService service) {
        super(service);
    }
}
