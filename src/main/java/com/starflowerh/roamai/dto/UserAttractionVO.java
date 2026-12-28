package com.starflowerh.roamai.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 用户已选择的收藏景点返回对象
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserAttractionVO {

    private Long attractionId;
    private String name;
    private Integer gender;
    private String role;
    private LocalDateTime selectedTime;
}
