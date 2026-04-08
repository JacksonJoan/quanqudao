package com.ruoyi.wms.service;

import com.ruoyi.wms.domain.vo.InventoryAlertVo;
import com.ruoyi.wms.domain.vo.WmsStatisticsVo;
import com.ruoyi.wms.mapper.WmsStatisticsMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * WMS统计Service
 *
 * @author wms
 * @date 2024-10-01
 */
@RequiredArgsConstructor
@Service
public class WmsStatisticsService {

    private final WmsStatisticsMapper wmsStatisticsMapper;

    /**
     * 获取总览统计数据（用于大屏）
     */
    public WmsStatisticsVo getStatisticsOverview() {
        return wmsStatisticsMapper.selectStatisticsOverview();
    }

    /**
     * 获取库存预警列表
     */
    public List<InventoryAlertVo> getInventoryAlertList() {
        return wmsStatisticsMapper.selectInventoryAlertList();
    }
}
