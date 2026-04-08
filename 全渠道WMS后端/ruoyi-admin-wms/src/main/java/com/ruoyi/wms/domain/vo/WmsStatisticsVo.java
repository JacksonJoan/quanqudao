package com.ruoyi.wms.domain.vo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * WMS统计数据视图对象
 *
 * @author wms
 * @date 2024-10-01
 */
@Data
public class WmsStatisticsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // ===== 总览数据 =====

    /**
     * 仓库总数
     */
    private Long warehouseCount;

    /**
     * 商品种类总数（SKU数）
     */
    private Long skuCount;

    /**
     * 往来单位总数
     */
    private Long merchantCount;

    /**
     * 渠道总数
     */
    private Long channelCount;

    // ===== 单据数据 =====

    /**
     * 待处理入库单数量
     */
    private Long pendingReceiptCount;

    /**
     * 今日入库单总数
     */
    private Long todayReceiptCount;

    /**
     * 待处理出库单数量
     */
    private Long pendingShipmentCount;

    /**
     * 今日出库单总数
     */
    private Long todayShipmentCount;

    /**
     * 库存预警数量（低库存SKU数）
     */
    private Long alertSkuCount;

    // ===== 库存数据 =====

    /**
     * 库存商品总数量（所有SKU库存之和）
     */
    private BigDecimal totalInventoryQuantity;

    /**
     * 库存总价值（成本价*数量之和）
     */
    private BigDecimal totalInventoryAmount;
}
