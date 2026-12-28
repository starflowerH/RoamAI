package com.starflowerh.roamai.service;

import com.starflowerh.roamai.common.Result;
import com.starflowerh.roamai.dto.AddUserAttractionDTO;
import com.starflowerh.roamai.dto.AttractionVO;
import com.starflowerh.roamai.dto.RemoveUserAttractionDTO;
import com.starflowerh.roamai.dto.SaveUserAttractionsDTO;
import com.starflowerh.roamai.dto.UpdateUserAttractionDTO;
import com.starflowerh.roamai.dto.UserAttractionVO;

import java.util.List;

public interface AttractionService {

    /** 查询景点列表（支持搜索） */
    Result<List<AttractionVO>> listAttractions(String keyword, Integer gender, String role);

    /** 查询用户当前已选择的收藏景点 */
    Result<List<UserAttractionVO>> listUserAttractions(Long userId);

    /** 整体保存用户收藏景点列表 */
    Result<String> saveUserAttractions(SaveUserAttractionsDTO dto);

    /** 新增单个收藏景点 */
    Result<String> addUserAttraction(AddUserAttractionDTO dto);

    /** 修改单个收藏景点 */
    Result<String> updateUserAttraction(UpdateUserAttractionDTO dto);

    /** 删除单个收藏景点 */
    Result<String> removeUserAttraction(RemoveUserAttractionDTO dto);
}
