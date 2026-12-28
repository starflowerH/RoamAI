package com.starflowerh.roamai.dto;

import lombok.Data;

/**
 * 删除单个收藏景点请求体
 */
@Data
public class RemoveUserAttractionDTO {

    /** 当前用户 ID */
    private Long userId;

    /** 要删除的景点 ID */
    private Long attractionId;
}
