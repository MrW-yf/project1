package com.mdd.admin.validate.petbox;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

import java.util.Date;

@Data
@ApiModel("环境监测数据搜素参数")
public class PetStatusDataSearchValidate implements Serializable {

    private static final long serialVersionUID = 1L;


    @ApiModelProperty(value = "活跃/不活跃")
    private String status;

    @ApiModelProperty(value = "记录时间")
    private Date recordTime;

}