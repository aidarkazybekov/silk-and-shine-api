package com.silkandshine.cms.service;

import com.silkandshine.base.service.BaseService;
import com.silkandshine.cms.dto.mapper.TestimonialMapper;
import com.silkandshine.cms.dto.request.TestimonialRequest;
import com.silkandshine.cms.dto.response.TestimonialResponse;
import com.silkandshine.cms.entity.Testimonial;
import com.silkandshine.cms.repository.TestimonialRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TestimonialService extends BaseService<Testimonial, TestimonialRequest, TestimonialResponse> {
    private final TestimonialRepository repository;
    private final TestimonialMapper mapper;

    public TestimonialService(TestimonialRepository repository, TestimonialMapper mapper) {
        super(repository, mapper);
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<TestimonialResponse> getActiveTestimonials() {
        return mapper.toResponseList(
            repository.findByActiveTrue(Sort.by("sortOrder"))
        );
    }
}
