package com.ruoyi.wms.domain.bo;

import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.mybatis.core.domain.BaseEntity;
import com.ruoyi.wms.domain.entity.Channel;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 渠道业务对象 wms_channel
 *
 * @author wms
 * @date 2024-10-01
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = Channel.class, reverseConvertGenerate = false)
public class ChannelBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "id不能为空", groups = {EditGroup.class})
    private Long id;

    /**
     * 渠道编号
     */
    @NotBlank(message = "渠道编号不能为空", groups = {AddGroup.class, EditGroup.class})
    private String channelCode;

    /**
     * 渠道名称
     */
    @NotBlank(message = "渠道名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String channelName;

    /**
     * 渠道类型（1=线上商城 2=线下门店 3=淘宝 4=京东 5=自营小程序 6=拼多多 7=抖音 8=其他第三方）
     */
    @NotNull(message = "渠道类型不能为空", groups = {AddGroup.class, EditGroup.class})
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
     * 关联仓库ID
     */
    private Long warehouseId;

    /**
     * 备注
     */
    private String remark;
}
