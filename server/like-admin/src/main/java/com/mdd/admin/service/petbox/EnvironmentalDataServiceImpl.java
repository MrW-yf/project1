package com.mdd.admin.service.petbox;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mdd.admin.validate.commons.PageValidate;

import com.mdd.admin.validate.petbox.EnvironmentalDataCreateValidate;
import com.mdd.admin.validate.petbox.EnvironmentalDataUpdateValidate;
import com.mdd.admin.validate.petbox.EnvironmentalDataSearchValidate;
import com.mdd.admin.vo.petbox.EnvironmentalDataListedVo;
import com.mdd.admin.vo.petbox.EnvironmentalDataDetailVo;
import com.mdd.common.core.PageResult;
import com.mdd.common.entity.petbox.EnvironmentalData;
import com.mdd.common.mapper.petbox.EnvironmentalDataMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.util.*;

/**
 * 环境监测数据实现类
 * @author LikeAdmin
 */
@Service
public class EnvironmentalDataServiceImpl implements IEnvironmentalDataService {
        
    @Resource
    EnvironmentalDataMapper environmentalDataMapper;

    /**
     * 环境监测数据列表
     *
     * @author LikeAdmin
     * @param pageValidate 分页参数
     * @param searchValidate 搜索参数
     * @return PageResult<EnvironmentalDataListedVo>
     */
    @Override
    public PageResult<EnvironmentalDataListedVo> list(PageValidate pageValidate, EnvironmentalDataSearchValidate searchValidate) {
        Integer page  = pageValidate.getPageNo();
        Integer limit = pageValidate.getPageSize();

        QueryWrapper<EnvironmentalData> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("id");

        environmentalDataMapper.setSearch(queryWrapper, searchValidate, new String[]{
            "=:temp:str",
            "=:rh:str",
            "=:petStatus=str",
            "=:recordTime@record_time:str",
        });

        IPage<EnvironmentalData> iPage = environmentalDataMapper.selectPage(new Page<>(page, limit), queryWrapper);

        List<EnvironmentalDataListedVo> list = new LinkedList<>();
        for(EnvironmentalData item : iPage.getRecords()) {
            EnvironmentalDataListedVo vo = new EnvironmentalDataListedVo();
            BeanUtils.copyProperties(item, vo);
            list.add(vo);
        }

        return PageResult.iPageHandle(iPage.getTotal(), iPage.getCurrent(), iPage.getSize(), list);
    }


    @Override
    public EnvironmentalDataDetailVo detail(Integer id) {
        EnvironmentalData model = environmentalDataMapper.selectOne(
                new QueryWrapper<EnvironmentalData>()
                    .eq("id", id)
                    .last("limit 1"));

        Assert.notNull(model, "数据不存在");

        EnvironmentalDataDetailVo vo = new EnvironmentalDataDetailVo();
        BeanUtils.copyProperties(model, vo);
        return vo;
    }


    @Override
    public void add(EnvironmentalDataCreateValidate createValidate) {
        EnvironmentalData model = new EnvironmentalData();
        model.setTemp(createValidate.getTemp());
        model.setRh(createValidate.getRh());
        model.setRecordTime(createValidate.getRecordTime());
        model.setPetStatus(createValidate.getPetStatus());
        environmentalDataMapper.insert(model);
    }

    /**
     * 环境监测数据编辑
     *
     * @author LikeAdmin
     * @param updateValidate 参数
     */
    @Override
    public void edit(EnvironmentalDataUpdateValidate updateValidate) {
        EnvironmentalData model = environmentalDataMapper.selectOne(
                new QueryWrapper<EnvironmentalData>()
                    .eq("id",  updateValidate.getId())
                    .last("limit 1"));

        Assert.notNull(model, "数据不存在!");

        model.setId(updateValidate.getId());
        model.setTemp(updateValidate.getTemp());
        model.setRh(updateValidate.getRh());
        model.setRecordTime(updateValidate.getRecordTime());
        environmentalDataMapper.updateById(model);
    }

    /**
     * 环境监测数据删除
     *
     * @author LikeAdmin
     * @param id 主键ID
     */
    @Override
    public void del(Integer id) {
        EnvironmentalData model = environmentalDataMapper.selectOne(
                new QueryWrapper<EnvironmentalData>()
                    .eq("id", id)
                    .last("limit 1"));

        Assert.notNull(model, "数据不存在!");

        environmentalDataMapper.delete(new QueryWrapper<EnvironmentalData>().eq("id", id));
    }

}
