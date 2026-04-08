package com.ruoyi.wms.domain.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.math.BigDecimal;

/**
 * 库存对象 wms_inventory
 * 核心改造：支持全渠道分仓库存
 * 一个商品（SKU）在不同仓库、不同渠道有独立的库存记录
 *
 * @author zcc
 * @date 2024-07-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("wms_inventory")
public class Inventory extends BaseEntity{

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 库存记录ID
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 规格ID
     */
    private Long skuId;
    /**
     * 所属仓库
     */
    private Long warehouseId;
    /**
     * 所属渠道（关联wms_channel表，NULL表示通用库存/共享库存）
     */
    private Long channelId;
    /**
     * 库存
     */
    private BigDecimal quantity;
    /**
     * 备注
     */
    private String remark;

}
