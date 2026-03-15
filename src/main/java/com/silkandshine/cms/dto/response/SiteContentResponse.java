package com.silkandshine.cms.dto.response;

import lombok.Data;

@Data
public class SiteContentResponse {
    private Long id;
    private String section;
    private String contentKey;
    private String contentValue;
    private String valueType;
}
