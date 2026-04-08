package com.ruoyi.wms.domain.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 渠道对象 wms_channel
 *
 * @author wms
 * @date 2024-10-01
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("wms_channel")
public class Channel extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 渠道编号
     */
    private String channelCode;

    /**
     * 渠道名称
     */
    private String channelName;

    /**
     * 渠道类型（1=线上商城 2=线下门店 3=淘宝 4=京东 5=自营小程序 6=拼多多 7=抖音 8=其他第三方）
     */
    private Integer channelType;

    /**
     * 渠道状态（0=禁用 1=启用）
     */
    private Integer status;

    /**
     * 负责人
     */
    private String contactPerson;

    /**
     * 联系电话
     */
    private String mobile;

    /**
     * 渠道地址
     */
    private String address;

    /**
     * 关联仓库ID（该渠道默认使用的仓库）
     */
    private Long warehouseId;

    /**
     * 备注
     */
    private String remark;
}
