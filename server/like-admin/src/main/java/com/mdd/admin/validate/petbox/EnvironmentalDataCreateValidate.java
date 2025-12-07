package com.mdd.admin.validate.petbox;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;

import java.util.Date;
import javax.validation.constraints.*;

@Data
@ApiModel("环境监测数据创建参数")
public class EnvironmentalDataCreateValidate implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotNull(message = "temp参数缺失")
    @ApiModelProperty(value = "温度（单位：摄氏度）")
    private BigDecimal temp;

    @NotNull(message = "rh参数缺失")
    @ApiModelProperty(value = "相对湿度（百分比）")
    private BigDecimal rh;

//    @NotNull(message = "宠物状态")
    @ApiModelProperty(value = "活跃/不活跃")
    private String petStatus;

//    @NotNull(message = "recordTime参数缺失")
    @ApiModelProperty(value = "记录时间")
    private Date recordTime;

}
