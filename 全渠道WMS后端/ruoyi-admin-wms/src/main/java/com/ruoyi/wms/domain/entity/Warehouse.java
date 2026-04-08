package com.ruoyi.wms.domain.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 仓库对象 wms_warehouse
 * 支持多仓库类型：总仓、门店仓、临时仓、前置仓
 *
 * @author wms
 * @date 2024-07-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("wms_warehouse")
public class Warehouse extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 仓库ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 仓库编号
     */
    private String warehouseCode;

    /**
     * 仓库名称
     */
    private String warehouseName;

    /**
     * 仓库类型（1=总仓 2=门店仓 3=临时仓 4=前置仓）
     */
    private Integer warehouseType;

    /**
     * 仓库地址
     */
    private String address;

    /**
     * 负责人
     */
    private String contactPerson;

    /**
     * 联系电话
     */
    private String mobile;

    /**
     * 状态（0=停用 1=启用）
     */
    private Integer status;

    /**
     * 排序
     */
    private Long orderNum;

    /**
     * 备注
     */
    private String remark;

}
