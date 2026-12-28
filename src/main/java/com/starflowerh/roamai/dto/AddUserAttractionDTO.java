package com.starflowerh.roamai.dto;

import lombok.Data;

/**
 * 新增单个收藏景点请求体
 */
@Data
public class AddUserAttractionDTO {

    /** 当前用户 ID */
    private Long userId;

    /** 要新增的景点 ID */
    private Long attractionId;
}
