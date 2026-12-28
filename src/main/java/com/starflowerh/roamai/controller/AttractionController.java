package com.starflowerh.roamai.controller;

import com.starflowerh.roamai.common.Result;
import com.starflowerh.roamai.dto.AddUserAttractionDTO;
import com.starflowerh.roamai.dto.AttractionVO;
import com.starflowerh.roamai.dto.RemoveUserAttractionDTO;
import com.starflowerh.roamai.dto.SaveUserAttractionsDTO;
import com.starflowerh.roamai.dto.UpdateUserAttractionDTO;
import com.starflowerh.roamai.dto.UserAttractionVO;
import com.starflowerh.roamai.service.AttractionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping({"/attraction", "/hero"}) // /hero 为旧路径兼容别名
@RequiredArgsConstructor
public class AttractionController {

    private final AttractionService attractionService;

    /**
     * 查询景点列表，支持按名称/定位搜索，也可按性别和定位筛选
     * GET /attraction/list?keyword=曜&gender=1&role=战士
     */
    @GetMapping("/list")
    public Result<List<AttractionVO>> listAttractions(@RequestParam(required = false) String keyword,
                                           @RequestParam(required = false) Integer gender,
                                           @RequestParam(required = false) String role) {
        return attractionService.listAttractions(keyword, gender, role);
    }

    /**
     * 查询当前用户的收藏景点列表
     * GET /attraction/my/list?userId=xxx
     */
    @GetMapping("/my/list")
    public Result<List<UserAttractionVO>> listMyAttractions(@RequestParam Long userId) {
        return attractionService.listUserAttractions(userId);
    }

    /**
     * 整体保存当前用户的收藏景点列表（首次选择 / 后续整体修改）
     * POST /attraction/my/save
     */
    @PostMapping("/my/save")
    public Result<String> saveMyAttractions(@RequestBody SaveUserAttractionsDTO dto) {
        return attractionService.saveUserAttractions(dto);
    }

    /**
     * 追加一个收藏景点
     * POST /attraction/my/add
     */
    @PostMapping("/my/add")
    public Result<String> addMyAttraction(@RequestBody AddUserAttractionDTO dto) {
        return attractionService.addUserAttraction(dto);
    }

    /**
     * 替换一个已选择的收藏景点
     * PUT /attraction/my/update
     */
    @PutMapping("/my/update")
    public Result<String> updateMyAttraction(@RequestBody UpdateUserAttractionDTO dto) {
        return attractionService.updateUserAttraction(dto);
    }

    /**
     * 删除一个已选择的收藏景点
     * POST /attraction/my/remove
     */
    @PostMapping("/my/remove")
    public Result<String> removeMyAttraction(@RequestBody RemoveUserAttractionDTO dto) {
        return attractionService.removeUserAttraction(dto);
    }
}
