package com.starflowerh.roamai.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 登录成功返回体
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponseVO {

    /** 用户ID */
    private Long userId;

    /** 身份权限：1-普通用户，2-管理员，3-开发者 */
    private Integer status;

    /** 当前已选择的收藏景点数量 */
    private Integer attractionCount;

    /** 当前是否需要选择收藏景点 */
    private Boolean needChooseAttraction;

    /** 当前已选择的收藏景点列表 */
    private List<UserAttractionVO> attractionList;
}


