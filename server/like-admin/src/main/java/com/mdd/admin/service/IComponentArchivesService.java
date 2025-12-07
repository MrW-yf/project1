package com.mdd.admin.service;

import com.mdd.admin.validate.commons.PageValidate;
import com.mdd.admin.validate.ComponentArchivesCreateValidate;
import com.mdd.admin.validate.ComponentArchivesUpdateValidate;
import com.mdd.admin.validate.ComponentArchivesSearchValidate;
import com.mdd.admin.vo.ComponentArchivesListedVo;
import com.mdd.admin.vo.ComponentArchivesDetailVo;
import com.mdd.common.core.PageResult;

/**
 * 元器件单位服务接口类
 * @author LikeAdmin
 */
public interface IComponentArchivesService {

    /**
     * 元器件单位列表
     *
     * @author LikeAdmin
     * @param pageValidate 分页参数
     * @param searchValidate 搜索参数
     * @return PageResult<ComponentArchivesListedVo>
     */
    PageResult<ComponentArchivesListedVo> list(PageValidate pageValidate, ComponentArchivesSearchValidate searchValidate);

    /**
     * 元器件单位详情
     *
     * @author LikeAdmin
     * @param id 主键ID
     * @return ComponentArchivesDetailVo
     */
    ComponentArchivesDetailVo detail(Integer id);

    /**
     * 元器件单位新增
     *
     * @author LikeAdmin
     * @param createValidate 参数
     */
    void add(ComponentArchivesCreateValidate createValidate);

    /**
     * 元器件单位编辑
     *
     * @author LikeAdmin
     * @param updateValidate 参数
     */
    void edit(ComponentArchivesUpdateValidate updateValidate);

    /**
     * 元器件单位删除
     *
     * @author LikeAdmin
     * @param id 主键ID
     */
    void del(Integer id);

}
