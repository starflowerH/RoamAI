package com.starflowerh.roamai.service.impl;

import com.starflowerh.roamai.common.Result;
import com.starflowerh.roamai.dto.AddUserAttractionDTO;
import com.starflowerh.roamai.dto.AttractionVO;
import com.starflowerh.roamai.dto.RemoveUserAttractionDTO;
import com.starflowerh.roamai.dto.SaveUserAttractionsDTO;
import com.starflowerh.roamai.dto.UpdateUserAttractionDTO;
import com.starflowerh.roamai.dto.UserAttractionVO;
import com.starflowerh.roamai.mapper.AttractionMapper;
import com.starflowerh.roamai.mapper.LoginMapper;
import com.starflowerh.roamai.mapper.UserAttractionMapper;
import com.starflowerh.roamai.pojo.Attraction;
import com.starflowerh.roamai.pojo.Login;
import com.starflowerh.roamai.service.AttractionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AttractionServiceImpl implements AttractionService {

    private static final int MAX_HERO_COUNT = 5;

    private final AttractionMapper attractionMapper;
    private final UserAttractionMapper userAttractionMapper;
    private final LoginMapper loginMapper;

    @Override
    public Result<List<AttractionVO>> listAttractions(String keyword, Integer gender, String role) {
        List<AttractionVO> attractions = attractionMapper.listAttractions(trimToNull(keyword), gender, trimToNull(role));
        return Result.success(attractions);
    }

    @Override
    public Result<List<UserAttractionVO>> listUserAttractions(Long userId) {
        Result<Login> userCheck = validateUser(userId);
        if (userCheck != null) {
            return Result.error(userCheck.getCode(), userCheck.getMessage());
        }
        return Result.success(userAttractionMapper.listByUserId(userId));
    }

    @Override
    @Transactional
    public Result<String> saveUserAttractions(SaveUserAttractionsDTO dto) {
        if (dto == null) {
            return Result.error(400, "请求体不能为空");
        }
        Result<Login> userCheck = validateUser(dto.getUserId());
        if (userCheck != null) {
            return Result.error(userCheck.getCode(), userCheck.getMessage());
        }

        List<Long> attractionIds = normalizeAttractionIds(dto.getAttractionIds());
        if (attractionIds == null) {
            return Result.error(400, "attractionIds 不能为空，若要清空请传空数组");
        }
        if (attractionIds.size() > MAX_HERO_COUNT) {
            return Result.error(400, "收藏景点最多只能选择 5 个");
        }
        if (!hasUniqueValues(attractionIds)) {
            return Result.error(400, "收藏景点不能重复选择");
        }
        Result<String> attractionCheck = validateAttractionIds(attractionIds);
        if (attractionCheck != null) {
            return attractionCheck;
        }

        userAttractionMapper.deleteByUserId(dto.getUserId());
        for (Long attractionId : attractionIds) {
            userAttractionMapper.insert(dto.getUserId(), attractionId);
        }

        if (attractionIds.isEmpty()) {
            return Result.success("收藏景点已清空");
        }
        return Result.success("收藏景点保存成功");
    }

    @Override
    public Result<String> addUserAttraction(AddUserAttractionDTO dto) {
        if (dto == null) {
            return Result.error(400, "请求体不能为空");
        }
        Result<Login> userCheck = validateUser(dto.getUserId());
        if (userCheck != null) {
            return Result.error(userCheck.getCode(), userCheck.getMessage());
        }
        if (dto.getAttractionId() == null) {
            return Result.error(400, "attractionId 不能为空");
        }
        Attraction attraction = attractionMapper.findById(dto.getAttractionId());
        if (attraction == null) {
            return Result.error(404, "景点不存在");
        }

        int currentCount = safeCount(userAttractionMapper.countByUserId(dto.getUserId()));
        if (currentCount >= MAX_HERO_COUNT) {
            return Result.error(400, "收藏景点最多只能选择 5 个");
        }
        if (safeCount(userAttractionMapper.countByUserIdAndAttractionId(dto.getUserId(), dto.getAttractionId())) > 0) {
            return Result.error(400, "该景点已经在你的收藏景点列表中");
        }

        userAttractionMapper.insert(dto.getUserId(), dto.getAttractionId());
        return Result.success("收藏景点添加成功");
    }

    @Override
    @Transactional
    public Result<String> updateUserAttraction(UpdateUserAttractionDTO dto) {
        if (dto == null) {
            return Result.error(400, "请求体不能为空");
        }
        Result<Login> userCheck = validateUser(dto.getUserId());
        if (userCheck != null) {
            return Result.error(userCheck.getCode(), userCheck.getMessage());
        }
        if (dto.getOldAttractionId() == null || dto.getNewAttractionId() == null) {
            return Result.error(400, "oldAttractionId 和 newAttractionId 不能为空");
        }
        if (dto.getOldAttractionId().equals(dto.getNewAttractionId())) {
            return Result.error(400, "新旧景点不能相同");
        }
        if (safeCount(userAttractionMapper.countByUserIdAndAttractionId(dto.getUserId(), dto.getOldAttractionId())) == 0) {
            return Result.error(400, "原收藏景点不存在，无法修改");
        }
        if (safeCount(userAttractionMapper.countByUserIdAndAttractionId(dto.getUserId(), dto.getNewAttractionId())) > 0) {
            return Result.error(400, "新的收藏景点已经存在，无需重复添加");
        }
        Attraction newAttraction = attractionMapper.findById(dto.getNewAttractionId());
        if (newAttraction == null) {
            return Result.error(404, "新的景点不存在");
        }

        userAttractionMapper.deleteByUserIdAndAttractionId(dto.getUserId(), dto.getOldAttractionId());
        userAttractionMapper.insert(dto.getUserId(), dto.getNewAttractionId());
        return Result.success("收藏景点修改成功");
    }

    @Override
    public Result<String> removeUserAttraction(RemoveUserAttractionDTO dto) {
        if (dto == null) {
            return Result.error(400, "请求体不能为空");
        }
        Result<Login> userCheck = validateUser(dto.getUserId());
        if (userCheck != null) {
            return Result.error(userCheck.getCode(), userCheck.getMessage());
        }
        if (dto.getAttractionId() == null) {
            return Result.error(400, "attractionId 不能为空");
        }
        if (safeCount(userAttractionMapper.countByUserIdAndAttractionId(dto.getUserId(), dto.getAttractionId())) == 0) {
            return Result.error(400, "该景点不在你的收藏景点列表中");
        }

        userAttractionMapper.deleteByUserIdAndAttractionId(dto.getUserId(), dto.getAttractionId());
        return Result.success("收藏景点删除成功");
    }

    private Result<Login> validateUser(Long userId) {
        if (userId == null) {
            return Result.error(400, "userId 不能为空");
        }
        Login user = loginMapper.findByUserId(userId);
        if (user == null) {
            return Result.error(404, "用户不存在");
        }
        return null;
    }

    private Result<String> validateAttractionIds(List<Long> attractionIds) {
        if (attractionIds.isEmpty()) {
            return null;
        }
        for (Long attractionId : attractionIds) {
            if (attractionId == null || attractionId <= 0) {
                return Result.error(400, "attractionIds 中存在非法景点 ID");
            }
        }
        Integer count = attractionMapper.countByIds(attractionIds);
        if (count == null || count != attractionIds.size()) {
            return Result.error(404, "存在无效的景点 ID，请重新选择");
        }
        return null;
    }

    private List<Long> normalizeAttractionIds(List<Long> attractionIds) {
        if (attractionIds == null) {
            return null;
        }
        List<Long> result = new ArrayList<>();
        for (Long attractionId : attractionIds) {
            result.add(attractionId);
        }
        return result;
    }

    private boolean hasUniqueValues(List<Long> values) {
        Set<Long> set = new LinkedHashSet<>(values);
        return set.size() == values.size();
    }

    private int safeCount(Integer count) {
        return count == null ? 0 : count;
    }

    private String trimToNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
