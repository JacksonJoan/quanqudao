package com.ruoyi.wms.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.excel.utils.ExcelUtil;
import com.ruoyi.common.idempotent.annotation.RepeatSubmit;
import com.ruoyi.common.log.annotation.Log;
import com.ruoyi.common.log.enums.BusinessType;
import com.ruoyi.common.mybatis.core.page.PageQuery;
import com.ruoyi.common.mybatis.core.page.TableDataInfo;
import com.ruoyi.common.web.core.BaseController;
import com.ruoyi.wms.domain.bo.ChannelBo;
import com.ruoyi.wms.domain.vo.ChannelVo;
import com.ruoyi.wms.service.ChannelService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 渠道管理
 *
 * @author wms
 * @date 2024-10-01
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/wms/channel")
public class ChannelController extends BaseController {

    private final ChannelService channelService;

    /**
     * 查询渠道列表（分页）
     */
    @SaCheckPermission("wms:channel:list")
    @GetMapping("/list")
    public TableDataInfo<ChannelVo> list(ChannelBo bo, PageQuery pageQuery) {
        return channelService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询全部渠道列表（不分页，用于下拉选择）
     */
    @SaCheckPermission("wms:channel:list")
    @GetMapping("/listNoPage")
    public R<List<ChannelVo>> listNoPage(ChannelBo bo) {
        return R.ok(channelService.queryList(bo));
    }

    /**
     * 导出渠道列表
     */
    @SaCheckPermission("wms:channel:list")
    @Log(title = "渠道管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ChannelBo bo, HttpServletResponse response) {
        List<ChannelVo> list = channelService.queryList(bo);
        ExcelUtil.exportExcel(list, "渠道数据", ChannelVo.class, response);
    }

    /**
     * 获取渠道详细信息
     */
    @SaCheckPermission("wms:channel:list")
    @GetMapping("/{id}")
    public R<ChannelVo> getInfo(@NotNull(message = "主键不能为空") @PathVariable Long id) {
        return R.ok(channelService.queryById(id));
    }

    /**
     * 新增渠道
     */
    @SaCheckPermission("wms:channel:edit")
    @Log(title = "渠道管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ChannelBo bo) {
        channelService.insertByBo(bo);
        return R.ok();
    }

    /**
     * 修改渠道
     */
    @SaCheckPermission("wms:channel:edit")
    @Log(title = "渠道管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ChannelBo bo) {
        channelService.updateByBo(bo);
        return R.ok();
    }

    /**
     * 删除渠道
     */
    @SaCheckPermission("wms:channel:edit")
    @Log(title = "渠道管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{id}")
    public R<Void> remove(@NotNull(message = "主键不能为空") @PathVariable Long id) {
        channelService.deleteById(id);
        return R.ok();
    }
}
