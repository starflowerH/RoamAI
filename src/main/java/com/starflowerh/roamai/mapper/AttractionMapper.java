package com.starflowerh.roamai.mapper;

import com.starflowerh.roamai.dto.AttractionVO;
import com.starflowerh.roamai.pojo.Attraction;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface AttractionMapper {

    /** 按主键查询景点 */
    Attraction findById(@Param("id") Long id);

    /** 按 ID 列表统计已存在的景点数量 */
    Integer countByIds(@Param("attractionIds") List<Long> attractionIds);

    /** 查询景点列表（支持名称/定位搜索） */
    List<AttractionVO> listAttractions(@Param("keyword") String keyword,
                            @Param("gender") Integer gender,
                            @Param("role") String role);
}
