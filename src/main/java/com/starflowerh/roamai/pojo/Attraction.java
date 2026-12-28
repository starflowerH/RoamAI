package com.starflowerh.roamai.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 景点表实体
 * 对应表：attraction
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Attraction {

    /** 主键 ID */
    private Long id;

    /** 景点名称 */
    private String name;

    /** 性别：0-未知，1-男，2-女 */
    private Integer gender;

    /** 景点定位，例如：法师、战士、射手 */
    private String role;

    /** 创建时间 */
    private LocalDateTime createTime;
}
