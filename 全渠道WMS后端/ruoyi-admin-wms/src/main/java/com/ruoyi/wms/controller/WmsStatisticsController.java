package com.ruoyi.wms.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.web.core.BaseController;
import com.ruoyi.wms.domain.vo.InventoryAlertVo;
import com.ruoyi.wms.domain.vo.WmsStatisticsVo;
import com.ruoyi.wms.service.WmsStatisticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * WMS数据统计接口（供大屏/报表使用）
 *
 * @author wms
 * @date 2024-10-01
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/wms/statistics")
public class WmsStatisticsController extends BaseController {

    private final WmsStatisticsService wmsStatisticsService;

    /**
     * 获取大屏总览统计数据
     * 包含：仓库数、SKU数、往来单位数、渠道数、待处理单据数、库存总量/总值、预警数
     */
    @SaCheckPermission("wms:statistics:overview")
    @GetMapping("/overview")
    public R<WmsStatisticsVo> getOverview() {
        return R.ok(wmsStatisticsService.getStatisticsOverview());
    }

    /**
     * 获取库存预警列表（库存低于预警值的SKU）
     */
    @SaCheckPermission("wms:statistics:overview")
    @GetMapping("/inventoryAlert")
    public R<List<InventoryAlertVo>> getInventoryAlertList() {
        return R.ok(wmsStatisticsService.getInventoryAlertList());
    }
}
