package com.starflowerh.roamai.mapper;

import com.starflowerh.roamai.dto.UserAttractionVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserAttractionMapper {

    /** 查询用户当前已选择的收藏景点列表 */
    List<UserAttractionVO> listByUserId(@Param("userId") Long userId);

    /** 统计用户当前已选择的收藏景点数量 */
    Integer countByUserId(@Param("userId") Long userId);

    /** 判断用户是否已选择某个景点 */
    Integer countByUserIdAndAttractionId(@Param("userId") Long userId,
                                   @Param("attractionId") Long attractionId);

    /** 新增用户收藏景点关联 */
    int insert(@Param("userId") Long userId,
               @Param("attractionId") Long attractionId);

    /** 删除用户的全部收藏景点关联 */
    int deleteByUserId(@Param("userId") Long userId);

    /** 删除用户的单个收藏景点关联 */
    int deleteByUserIdAndAttractionId(@Param("userId") Long userId,
                                @Param("attractionId") Long attractionId);
}
