package com.mdd.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.github.yulichang.query.MPJQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mdd.admin.validate.commons.PageValidate;
import com.mdd.admin.service.IComponentArchivesService;
import com.mdd.admin.validate.ComponentArchivesCreateValidate;
import com.mdd.admin.validate.ComponentArchivesUpdateValidate;
import com.mdd.admin.validate.ComponentArchivesSearchValidate;
import com.mdd.admin.vo.ComponentArchivesListedVo;
import com.mdd.admin.vo.ComponentArchivesDetailVo;
import com.mdd.common.config.GlobalConfig;
import com.mdd.common.core.PageResult;
import com.mdd.common.entity.ComponentArchives;
import com.mdd.common.mapper.ComponentArchivesMapper;
import com.mdd.common.util.ListUtils;
import com.mdd.common.util.TimeUtils;
import com.mdd.common.util.UrlUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.util.*;

/**
 * 元器件单位实现类
 * @author LikeAdmin
 */
@Service
public class ComponentArchivesServiceImpl implements IComponentArchivesService {
        
    @Resource
    ComponentArchivesMapper componentArchivesMapper;

    /**
     * 元器件单位列表
     *
     * @author LikeAdmin
     * @param pageValidate 分页参数
     * @param searchValidate 搜索参数
     * @return PageResult<ComponentArchivesListedVo>
     */
    @Override
    public PageResult<ComponentArchivesListedVo> list(PageValidate pageValidate, ComponentArchivesSearchValidate searchValidate) {
        Integer page  = pageValidate.getPageNo();
        Integer limit = pageValidate.getPageSize();

        QueryWrapper<ComponentArchives> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("序号");

        componentArchivesMapper.setSearch(queryWrapper, searchValidate, new String[]{
            "=:编码:str",
        });

        IPage<ComponentArchives> iPage = componentArchivesMapper.selectPage(new Page<>(page, limit), queryWrapper);

        List<ComponentArchivesListedVo> list = new LinkedList<>();
        for(ComponentArchives item : iPage.getRecords()) {
            ComponentArchivesListedVo vo = new ComponentArchivesListedVo();
            BeanUtils.copyProperties(item, vo);
            list.add(vo);
        }

        return PageResult.iPageHandle(iPage.getTotal(), iPage.getCurrent(), iPage.getSize(), list);
    }

    /**
     * 元器件单位详情
     *
     * @author LikeAdmin
     * @param id 主键参数
     * @return ComponentArchives
     */
    @Override
    public ComponentArchivesDetailVo detail(Integer id) {
        ComponentArchives model = componentArchivesMapper.selectOne(
                new QueryWrapper<ComponentArchives>()
                    .eq("序号", id)
                    .last("limit 1"));

        Assert.notNull(model, "数据不存在");

        ComponentArchivesDetailVo vo = new ComponentArchivesDetailVo();
        BeanUtils.copyProperties(model, vo);
        return vo;
    }

    /**
     * 元器件单位新增
     *
     * @author LikeAdmin
     * @param createValidate 参数
     */
    @Override
    public void add(ComponentArchivesCreateValidate createValidate) {
        ComponentArchives model = new ComponentArchives();
        model.set编码(createValidate.get编码());
        componentArchivesMapper.insert(model);
    }

    /**
     * 元器件单位编辑
     *
     * @author LikeAdmin
     * @param updateValidate 参数
     */
    @Override
    public void edit(ComponentArchivesUpdateValidate updateValidate) {
        ComponentArchives model = componentArchivesMapper.selectOne(
                new QueryWrapper<ComponentArchives>()
                    .eq("序号",  updateValidate.get序号())
                    .last("limit 1"));

        Assert.notNull(model, "数据不存在!");

        model.set序号(updateValidate.get序号());
        model.set编码(updateValidate.get编码());
        componentArchivesMapper.updateById(model);
    }

    /**
     * 元器件单位删除
     *
     * @author LikeAdmin
     * @param id 主键ID
     */
    @Override
    public void del(Integer id) {
        ComponentArchives model = componentArchivesMapper.selectOne(
                new QueryWrapper<ComponentArchives>()
                    .eq("序号", id)
                    .last("limit 1"));

        Assert.notNull(model, "数据不存在!");

        componentArchivesMapper.delete(new QueryWrapper<ComponentArchives>().eq("序号", id));
    }

}
