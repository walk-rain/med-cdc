package com.ruoyi.project.dbz.service;

import java.util.List;
import com.ruoyi.project.dbz.domain.McSystem;

/**
 * 系统信息Service接口
 *
 * @author ruoyi
 * @date 2023-10-30
 */
public interface IMcSystemService
{
    /**
     * 查询系统信息
     *
     * @param id 系统信息主键
     * @return 系统信息
     */
    public McSystem selectMcSystemById(Long id);

    /**
     * 查询系统信息列表
     *
     * @param mcSystem 系统信息
     * @return 系统信息集合
     */
    public List<McSystem> selectMcSystemList(McSystem mcSystem);

    /**
     * 新增系统信息
     *
     * @param mcSystem 系统信息
     * @return 结果
     */
    public int insertMcSystem(McSystem mcSystem);

    /**
     * 修改系统信息
     *
     * @param mcSystem 系统信息
     * @return 结果
     */
    public int updateMcSystem(McSystem mcSystem);

    /**
     * 批量删除系统信息
     *
     * @param ids 需要删除的系统信息主键集合
     * @return 结果
     */
    public int deleteMcSystemByIds(Long[] ids);

    /**
     * 删除系统信息信息
     *
     * @param id 系统信息主键
     * @return 结果
     */
    public int deleteMcSystemById(Long id);
}