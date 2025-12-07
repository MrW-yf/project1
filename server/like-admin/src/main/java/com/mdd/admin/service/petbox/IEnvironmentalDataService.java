package com.mdd.admin.service.petbox;

import com.mdd.admin.validate.commons.PageValidate;
import com.mdd.admin.validate.petbox.EnvironmentalDataCreateValidate;
import com.mdd.admin.validate.petbox.EnvironmentalDataUpdateValidate;
import com.mdd.admin.validate.petbox.EnvironmentalDataSearchValidate;
import com.mdd.admin.vo.petbox.EnvironmentalDataListedVo;
import com.mdd.admin.vo.petbox.EnvironmentalDataDetailVo;
import com.mdd.common.core.PageResult;


public interface IEnvironmentalDataService {


    PageResult<EnvironmentalDataListedVo> list(PageValidate pageValidate, EnvironmentalDataSearchValidate searchValidate);


    EnvironmentalDataDetailVo detail(Integer id);


    void add(EnvironmentalDataCreateValidate createValidate);


    void edit(EnvironmentalDataUpdateValidate updateValidate);


    void del(Integer id);

}
