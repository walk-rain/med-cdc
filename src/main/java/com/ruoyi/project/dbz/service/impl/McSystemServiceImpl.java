package com.ruoyi.project.dbz.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.project.dbz.mapper.McSystemMapper;
import com.ruoyi.project.dbz.domain.McSystem;
import com.ruoyi.project.dbz.service.IMcSystemService;

/**
 * 系统信息Service业务层处理
 *
 * @author ruoyi
 * @date 2023-10-30
 */
@Service
public class McSystemServiceImpl implements IMcSystemService
{
    @Autowired
    private McSystemMapper mcSystemMapper;

    /**
     * 查询系统信息
     *
     * @param id 系统信息主键
     * @return 系统信息
     */
    @Override
    public McSystem selectMcSystemById(Long id)
    {
        return mcSystemMapper.selectMcSystemById(id);
    }

    /**
     * 查询系统信息列表
     *
     * @param mcSystem 系统信息
     * @return 系统信息
     */
    @Override
    public List<McSystem> selectMcSystemList(McSystem mcSystem)
    {
        return mcSystemMapper.selectMcSystemList(mcSystem);
    }

    /**
     * 新增系统信息
     *
     * @param mcSystem 系统信息
     * @return 结果
     */
    @Override
    public int insertMcSystem(McSystem mcSystem)
    {
        mcSystem.setCreateTime(DateUtils.getNowDate());
        return mcSystemMapper.insertMcSystem(mcSystem);
    }

    /**
     * 修改系统信息
     *
     * @param mcSystem 系统信息
     * @return 结果
     */
    @Override
    public int updateMcSystem(McSystem mcSystem)
    {
        mcSystem.setUpdateTime(DateUtils.getNowDate());
        return mcSystemMapper.updateMcSystem(mcSystem);
    }

    /**
     * 批量删除系统信息
     *
     * @param ids 需要删除的系统信息主键
     * @return 结果
     */
    @Override
    public int deleteMcSystemByIds(Long[] ids)
    {
        return mcSystemMapper.deleteMcSystemByIds(ids);
    }

    /**
     * 删除系统信息信息
     *
     * @param id 系统信息主键
     * @return 结果
     */
    @Override
    public int deleteMcSystemById(Long id)
    {
        return mcSystemMapper.deleteMcSystemById(id);
    }
}