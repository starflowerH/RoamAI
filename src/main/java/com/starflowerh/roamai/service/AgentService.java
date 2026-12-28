package com.starflowerh.roamai.service;

import com.starflowerh.roamai.common.Result;
import com.starflowerh.roamai.dto.AgentCreateDTO;
import com.starflowerh.roamai.dto.AgentManageVO;
import com.starflowerh.roamai.dto.AgentUseResponseVO;
import com.starflowerh.roamai.dto.AgentUserVO;
import com.starflowerh.roamai.dto.UpdateAgentConfigStatusDTO;
import com.starflowerh.roamai.dto.UseAgentDTO;

import java.util.List;

public interface AgentService {

    /** 普通用户查看可用 Agent 列表 */
    Result<List<AgentUserVO>> listAvailableAgents(Long userId);

    /** 普通用户直接调用 Agent */
    Result<AgentUseResponseVO> useAgent(UseAgentDTO dto);

    /** 开发者新增 Agent 配置 */
    Result<Long> addAgent(AgentCreateDTO dto);

    /** 开发者查看全部 Agent 配置 */
    Result<List<AgentManageVO>> listAllAgents(Long operatorUserId);

    /** 开发者启停 Agent */
    Result<String> updateAgentStatus(UpdateAgentConfigStatusDTO dto);
}
