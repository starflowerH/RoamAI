package com.starflowerh.roamai.dto;

import lombok.Data;

/**
 * 修改单个收藏景点请求体
 */
@Data
public class UpdateUserAttractionDTO {

    /** 当前用户 ID */
    private Long userId;

    /** 原收藏景点 ID */
    private Long oldAttractionId;

    /** 新收藏景点 ID */
    private Long newAttractionId;
}
