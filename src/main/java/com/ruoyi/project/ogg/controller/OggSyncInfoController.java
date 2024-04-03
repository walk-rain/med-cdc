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
import com.ruoyi.project.ogg.domain.OggSyncInfo;
import com.ruoyi.project.ogg.service.IOggSyncInfoService;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.page.TableDataInfo;

/**
 * ogg部署信息Controller
 *
 * @author ruoyi
 * @date 2024-03-29
 */
@RestController
@RequestMapping("/ogg/info")
public class OggSyncInfoController extends BaseController
{
  @Autowired
  private IOggSyncInfoService oggSyncInfoService;

  /**
   * 查询ogg部署信息列表
   */
  @PreAuthorize("@ss.hasPermi('ogg:info:list')")
  @GetMapping("/list")
  public TableDataInfo list(OggSyncInfo oggSyncInfo)
  {
    startPage();
    List<OggSyncInfo> list = oggSyncInfoService.selectOggSyncInfoList(oggSyncInfo);
    return getDataTable(list);
  }

  /**
   * 导出ogg部署信息列表
   */
  @PreAuthorize("@ss.hasPermi('ogg:info:export')")
  @Log(title = "ogg部署信息", businessType = BusinessType.EXPORT)
  @PostMapping("/export")
  public void export(HttpServletResponse response, OggSyncInfo oggSyncInfo)
  {
    List<OggSyncInfo> list = oggSyncInfoService.selectOggSyncInfoList(oggSyncInfo);
    ExcelUtil<OggSyncInfo> util = new ExcelUtil<OggSyncInfo>(OggSyncInfo.class);
    util.exportExcel(response, list, "ogg部署信息数据");
  }

  /**
   * 获取ogg部署信息详细信息
   */
  @PreAuthorize("@ss.hasPermi('ogg:info:query')")
  @GetMapping(value = "/{id}")
  public AjaxResult getInfo(@PathVariable("id") Long id)
  {
    return success(oggSyncInfoService.selectOggSyncInfoById(id));
  }

  /**
   * 新增ogg部署信息
   */
  @PreAuthorize("@ss.hasPermi('ogg:info:add')")
  @Log(title = "ogg部署信息", businessType = BusinessType.INSERT)
  @PostMapping
  public AjaxResult add(@RequestBody OggSyncInfo oggSyncInfo)
  {
    return toAjax(oggSyncInfoService.insertOggSyncInfo(oggSyncInfo));
  }

  /**
   * 修改ogg部署信息
   */
  @PreAuthorize("@ss.hasPermi('ogg:info:edit')")
  @Log(title = "ogg部署信息", businessType = BusinessType.UPDATE)
  @PutMapping
  public AjaxResult edit(@RequestBody OggSyncInfo oggSyncInfo)
  {
    return toAjax(oggSyncInfoService.updateOggSyncInfo(oggSyncInfo));
  }

  /**
   * 删除ogg部署信息
   */
  @PreAuthorize("@ss.hasPermi('ogg:info:remove')")
  @Log(title = "ogg部署信息", businessType = BusinessType.DELETE)
  @DeleteMapping("/{ids}")
  public AjaxResult remove(@PathVariable Long[] ids)
  {
    return toAjax(oggSyncInfoService.deleteOggSyncInfoByIds(ids));
  }
}
