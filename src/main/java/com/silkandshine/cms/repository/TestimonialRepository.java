package com.silkandshine.cms.repository;

import com.silkandshine.base.repository.BaseRepository;
import com.silkandshine.cms.entity.Testimonial;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface TestimonialRepository extends BaseRepository<Testimonial> {
    List<Testimonial> findByActiveTrue(Sort sort);
}
