package com.starflowerh.roamai.dto;

import lombok.Data;

import java.util.List;

/**
 * 保存用户收藏景点列表请求体
 * 适用于首次选择或后续整体修改
 */
@Data
public class SaveUserAttractionsDTO {

    /** 当前用户 ID */
    private Long userId;

    /** 收藏景点 ID 列表，最多 5 个 */
    private List<Long> attractionIds;
}
