package com.mdd.admin.vo.petbox;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

import java.util.Date;

@Data
@ApiModel("环境监测数据列表Vo")
public class PetStatusDataListedVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "")
    private Long id;

    @ApiModelProperty(value = "宠物状态")
    private String status;

    @ApiModelProperty(value = "记录时间")
    private Date recordTime;


}
