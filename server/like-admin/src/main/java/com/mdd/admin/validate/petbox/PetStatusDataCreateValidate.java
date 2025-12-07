package com.mdd.admin.validate.petbox;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;



@Data
@ApiModel("环境监测数据创建参数")
public class PetStatusDataCreateValidate implements Serializable {

    private static final long serialVersionUID = 1L;


    //    @NotNull(message = "宠物状态")
    @ApiModelProperty(value = "活跃/不活跃")
    private String status;

    //    @NotNull(message = "recordTime参数缺失")
    @ApiModelProperty(value = "记录时间")
    private Date recordTime;

}

