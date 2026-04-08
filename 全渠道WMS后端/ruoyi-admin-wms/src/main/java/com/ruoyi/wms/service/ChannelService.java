package com.ruoyi.wms.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.constant.HttpStatus;
import com.ruoyi.common.core.exception.ServiceException;
import com.ruoyi.common.core.utils.MapstructUtils;
import com.ruoyi.common.core.utils.StringUtils;
import com.ruoyi.common.mybatis.core.page.PageQuery;
import com.ruoyi.common.mybatis.core.page.TableDataInfo;
import com.ruoyi.wms.domain.bo.ChannelBo;
import com.ruoyi.wms.domain.entity.Channel;
import com.ruoyi.wms.domain.vo.ChannelVo;
import com.ruoyi.wms.mapper.ChannelMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

/**
 * 渠道Service业务层处理
 *
 * @author wms
 * @date 2024-10-01
 */
@RequiredArgsConstructor
@Service
public class ChannelService {

    private final ChannelMapper channelMapper;

    /**
     * 查询渠道
     */
    public ChannelVo queryById(Long id) {
        return channelMapper.selectVoById(id);
    }

    /**
     * 分页查询渠道列表
     */
    public TableDataInfo<ChannelVo> queryPageList(ChannelBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Channel> lqw = buildQueryWrapper(bo);
        Page<ChannelVo> result = channelMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询全部渠道列表（不分页）
     */
    public List<ChannelVo> queryList(ChannelBo bo) {
        LambdaQueryWrapper<Channel> lqw = buildQueryWrapper(bo);
        return channelMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<Channel> buildQueryWrapper(ChannelBo bo) {
        LambdaQueryWrapper<Channel> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getChannelName()), Channel::getChannelName, bo.getChannelName());
        lqw.eq(StringUtils.isNotBlank(bo.getChannelCode()), Channel::getChannelCode, bo.getChannelCode());
        lqw.eq(bo.getChannelType() != null, Channel::getChannelType, bo.getChannelType());
        lqw.eq(bo.getStatus() != null, Channel::getStatus, bo.getStatus());
        lqw.orderByAsc(Channel::getId);
        return lqw;
    }

    /**
     * 新增渠道
     */
    public void insertByBo(ChannelBo bo) {
        // 校验渠道编号唯一性
        LambdaQueryWrapper<Channel> lqw = Wrappers.lambdaQuery();
        lqw.eq(Channel::getChannelCode, bo.getChannelCode());
        if (channelMapper.exists(lqw)) {
            throw new ServiceException("渠道编号已存在，请更换！", HttpStatus.CONFLICT);
        }
        Channel add = MapstructUtils.convert(bo, Channel.class);
        channelMapper.insert(add);
    }

    /**
     * 修改渠道
     */
    public void updateByBo(ChannelBo bo) {
        // 校验编号唯一性（排除自身）
        LambdaQueryWrapper<Channel> lqw = Wrappers.lambdaQuery();
        lqw.eq(Channel::getChannelCode, bo.getChannelCode());
        lqw.ne(Channel::getId, bo.getId());
        if (channelMapper.exists(lqw)) {
            throw new ServiceException("渠道编号已存在，请更换！", HttpStatus.CONFLICT);
        }
        Channel update = MapstructUtils.convert(bo, Channel.class);
        channelMapper.updateById(update);
    }

    /**
     * 删除渠道
     */
    public void deleteById(Long id) {
        channelMapper.deleteById(id);
    }

    /**
     * 批量删除渠道
     */
    public void deleteByIds(Collection<Long> ids) {
        channelMapper.deleteBatchIds(ids);
    }
}
