package com.starflowerh.roamai.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 景点列表返回对象
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AttractionVO {

    private Long id;
    private String name;
    private Integer gender;
    private String role;
}
