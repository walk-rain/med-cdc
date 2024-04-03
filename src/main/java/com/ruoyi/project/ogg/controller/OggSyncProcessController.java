package com.ruoyi.project.ogg.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.framework.aspectj.lang.annotation.Log;
import com.ruoyi.framework.aspectj.lang.enums.BusinessType;
import com.ruoyi.project.ogg.domain.OggSyncProcess;
import com.ruoyi.project.ogg.service.IOggSyncProcessService;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.page.TableDataInfo;

/**
 * ogg同步进程Controller
 *
 * @author ruoyi
 * @date 2024-03-30
 */
@RestController
@RequestMapping("/ogg/process")
public class OggSyncProcessController extends BaseController
{
  @Autowired
  private IOggSyncProcessService oggSyncProcessService;

  /**
   * 查询ogg同步进程列表
   */
  @PreAuthorize("@ss.hasPermi('ogg:process:list')")
  @GetMapping("/list")
  public TableDataInfo list(OggSyncProcess oggSyncProcess)
  {
    oggSyncProcessService.modifyOggSyncProcess(oggSyncProcess.getOggSyncInfoId());
    startPage();
    List<OggSyncProcess> list = oggSyncProcessService.selectOggSyncProcessList(oggSyncProcess);
    return getDataTable(list);
  }

  /**
   * 导出ogg同步进程列表
   */
  @PreAuthorize("@ss.hasPermi('ogg:process:export')")
  @Log(title = "ogg同步进程", businessType = BusinessType.EXPORT)
  @PostMapping("/export")
  public void export(HttpServletResponse response, OggSyncProcess oggSyncProcess)
  {
    List<OggSyncProcess> list = oggSyncProcessService.selectOggSyncProcessList(oggSyncProcess);
    ExcelUtil<OggSyncProcess> util = new ExcelUtil<OggSyncProcess>(OggSyncProcess.class);
    util.exportExcel(response, list, "ogg同步进程数据");
  }

  /**
   * 获取ogg同步进程详细信息
   */
  @PreAuthorize("@ss.hasPermi('ogg:process:query')")
  @GetMapping(value = "/{id}")
  public AjaxResult getInfo(@PathVariable("id") Long id)
  {
    return success(oggSyncProcessService.selectOggSyncProcessById(id));
  }

  /**
   * 新增ogg同步进程
   */
  @PreAuthorize("@ss.hasPermi('ogg:process:add')")
  @Log(title = "ogg同步进程", businessType = BusinessType.INSERT)
  @PostMapping
  public AjaxResult add(@RequestBody OggSyncProcess oggSyncProcess)
  {
    return toAjax(oggSyncProcessService.insertOggSyncProcess(oggSyncProcess));
  }

  /**
   * 修改ogg同步进程
   */
  @PreAuthorize("@ss.hasPermi('ogg:process:edit')")
  @Log(title = "ogg同步进程", businessType = BusinessType.UPDATE)
  @PutMapping
  public AjaxResult edit(@RequestBody OggSyncProcess oggSyncProcess)
  {
    return toAjax(oggSyncProcessService.updateOggSyncProcess(oggSyncProcess));
  }

  /**
   * 删除ogg同步进程
   */
  @PreAuthorize("@ss.hasPermi('ogg:process:remove')")
  @Log(title = "ogg同步进程", businessType = BusinessType.DELETE)
  @DeleteMapping("/{ids}")
  public AjaxResult remove(@PathVariable Long[] ids)
  {
    return toAjax(oggSyncProcessService.deleteOggSyncProcessByIds(ids));
  }
}

