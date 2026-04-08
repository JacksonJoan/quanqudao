package com.ruoyi.wms.mapper;

import com.ruoyi.wms.domain.vo.InventoryAlertVo;
import com.ruoyi.wms.domain.vo.WmsStatisticsVo;
import java.util.List;

/**
 * WMS统计Mapper接口
 *
 * @author wms
 * @date 2024-10-01
 */
public interface WmsStatisticsMapper {

    /**
     * 查询总览统计数据
     */
    WmsStatisticsVo selectStatisticsOverview();

    /**
     * 查询库存预警列表（当前库存 < 最低库存）
     */
    List<InventoryAlertVo> selectInventoryAlertList();
}
