package com.mdd.admin.controller.petbox;

import com.mdd.admin.aop.Log;
import com.mdd.admin.service.petbox.IEnvironmentalDataService;
import com.mdd.admin.validate.commons.IdValidate;
import com.mdd.admin.validate.petbox.EnvironmentalDataCreateValidate;
import com.mdd.admin.validate.petbox.EnvironmentalDataUpdateValidate;
import com.mdd.admin.validate.petbox.EnvironmentalDataSearchValidate;
import com.mdd.admin.validate.commons.PageValidate;
import com.mdd.admin.vo.petbox.EnvironmentalDataListedVo;
import com.mdd.admin.vo.petbox.EnvironmentalDataDetailVo;
import com.mdd.common.core.AjaxResult;
import com.mdd.common.core.PageResult;
import com.mdd.common.validator.annotation.IDMust;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("api/data")
@Api(tags = "环境监测数据管理")
public class EnvironmentalDataController {

    @Resource
    IEnvironmentalDataService iEnvironmentalDataService;

    @GetMapping("/list")
    @ApiOperation(value="环境监测数据列表")
    public AjaxResult<PageResult<EnvironmentalDataListedVo>> list(@Validated PageValidate pageValidate,
                                                     @Validated EnvironmentalDataSearchValidate searchValidate) {
        PageResult<EnvironmentalDataListedVo> list = iEnvironmentalDataService.list(pageValidate, searchValidate);
        return AjaxResult.success(list);
    }



    @GetMapping("/detail")
    @ApiOperation(value="环境监测数据详情")
    public AjaxResult<EnvironmentalDataDetailVo> detail(@Validated @IDMust() @RequestParam("id") Integer id) {
        EnvironmentalDataDetailVo detail = iEnvironmentalDataService.detail(id);
        return AjaxResult.success(detail);
    }

    @Log(title = "环境监测数据新增")
    @PostMapping("/add")
    @ApiOperation(value="环境监测数据新增")
    public AjaxResult<Object> add(@Validated @RequestBody EnvironmentalDataCreateValidate createValidate) {
        iEnvironmentalDataService.add(createValidate);
        return AjaxResult.success();
    }

    @Log(title = "环境监测数据编辑")
    @PostMapping("/edit")
    @ApiOperation(value="环境监测数据编辑")
    public AjaxResult<Object> edit(@Validated @RequestBody EnvironmentalDataUpdateValidate updateValidate) {
        iEnvironmentalDataService.edit(updateValidate);
        return AjaxResult.success();
    }

    @Log(title = "环境监测数据删除")
    @PostMapping("/del")
    @ApiOperation(value="环境监测数据删除")
    public AjaxResult<Object> del(@Validated @RequestBody IdValidate idValidate) {
        iEnvironmentalDataService.del(idValidate.getId());
        return AjaxResult.success();
    }

}
