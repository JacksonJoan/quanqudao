package com.ruoyi.wms.domain.vo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 库存预警视图对象
 *
 * @author wms
 * @date 2024-10-01
 */
@Data
public class InventoryAlertVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * SKU ID
     */
    private Long skuId;

    /**
     * 规格名称
     */
    private String skuName;

    /**
     * 规格编码
     */
    private String skuCode;

    /**
     * 商品名称
     */
    private String itemName;

    /**
     * 商品编码
     */
    private String itemCode;

    /**
     * 仓库ID
     */
    private Long warehouseId;

    /**
     * 仓库名称
     */
    private String warehouseName;

    /**
     * 当前库存数量
     */
    private BigDecimal currentQuantity;

    /**
     * 预警数量（最低库存）
     */
    private BigDecimal minQuantity;

    /**
     * 缺口数量（minQuantity - currentQuantity）
     */
    private BigDecimal gapQuantity;
}
