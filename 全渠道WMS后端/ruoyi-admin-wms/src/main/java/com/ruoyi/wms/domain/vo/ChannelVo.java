package com.ruoyi.wms.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.excel.annotation.ExcelDictFormat;
import com.ruoyi.common.excel.convert.ExcelDictConvert;
import com.ruoyi.wms.domain.entity.Channel;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 渠道视图对象 wms_channel
 *
 * @author wms
 * @date 2024-10-01
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = Channel.class)
public class ChannelVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "渠道ID")
    private Long id;

    /**
     * 渠道编号
     */
    @ExcelProperty(value = "渠道编号")
    private String channelCode;

    /**
     * 渠道名称
     */
    @ExcelProperty(value = "渠道名称")
    private String channelName;

    /**
     * 渠道类型
     */
    @ExcelProperty(value = "渠道类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "channel_type")
    private Integer channelType;

    /**
     * 渠道状态
     */
    @ExcelProperty(value = "渠道状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "0=禁用,1=启用")
    private Integer status;

    /**
     * 负责人
     */
    @ExcelProperty(value = "负责人")
    private String contactPerson;

    /**
     * 联系电话
     */
    @ExcelProperty(value = "联系电话")
    private String mobile;

    /**
     * 渠道地址
     */
    @ExcelProperty(value = "渠道地址")
    private String address;

    /**
     * 关联仓库ID
     */
    @ExcelProperty(value = "关联仓库ID")
    private Long warehouseId;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;
}
