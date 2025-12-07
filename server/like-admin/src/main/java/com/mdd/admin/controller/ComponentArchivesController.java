package com.mdd.admin.controller;

import com.mdd.admin.aop.Log;
import com.mdd.admin.service.IComponentArchivesService;
import com.mdd.admin.validate.commons.IdValidate;
import com.mdd.admin.validate.ComponentArchivesCreateValidate;
import com.mdd.admin.validate.ComponentArchivesUpdateValidate;
import com.mdd.admin.validate.ComponentArchivesSearchValidate;
import com.mdd.admin.validate.commons.PageValidate;
import com.mdd.admin.vo.ComponentArchivesListedVo;
import com.mdd.admin.vo.ComponentArchivesDetailVo;
import com.mdd.common.core.AjaxResult;
import com.mdd.common.core.PageResult;
import com.mdd.common.validator.annotation.IDMust;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("api/archives")
@Api(tags = "元器件单位管理")
public class ComponentArchivesController {

    @Resource
    IComponentArchivesService iComponentArchivesService;

    @GetMapping("/list")
    @ApiOperation(value="元器件单位列表")
    public AjaxResult<PageResult<ComponentArchivesListedVo>> list(@Validated PageValidate pageValidate,
                                                     @Validated ComponentArchivesSearchValidate searchValidate) {
        PageResult<ComponentArchivesListedVo> list = iComponentArchivesService.list(pageValidate, searchValidate);
        return AjaxResult.success(list);
    }

    @GetMapping("/detail")
    @ApiOperation(value="元器件单位详情")
    public AjaxResult<ComponentArchivesDetailVo> detail(@Validated @IDMust() @RequestParam("id") Integer id) {
        ComponentArchivesDetailVo detail = iComponentArchivesService.detail(id);
        return AjaxResult.success(detail);
    }

    @Log(title = "元器件单位新增")
    @PostMapping("/add")
    @ApiOperation(value="元器件单位新增")
    public AjaxResult<Object> add(@Validated @RequestBody ComponentArchivesCreateValidate createValidate) {
        iComponentArchivesService.add(createValidate);
        return AjaxResult.success();
    }

    @Log(title = "元器件单位编辑")
    @PostMapping("/edit")
    @ApiOperation(value="元器件单位编辑")
    public AjaxResult<Object> edit(@Validated @RequestBody ComponentArchivesUpdateValidate updateValidate) {
        iComponentArchivesService.edit(updateValidate);
        return AjaxResult.success();
    }

    @Log(title = "元器件单位删除")
    @PostMapping("/del")
    @ApiOperation(value="元器件单位删除")
    public AjaxResult<Object> del(@Validated @RequestBody IdValidate idValidate) {
        iComponentArchivesService.del(idValidate.getId());
        return AjaxResult.success();
    }

}
