package com.mdd.admin.validate.petbox;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.io.Serializable;
import javax.validation.constraints.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.util.Date;
import com.mdd.common.validator.annotation.IDMust;

/**
 * 环境监测数据参数
 * @author LikeAdmin
 */
@Data
@ApiModel("环境监测数据更新参数")
public class EnvironmentalDataUpdateValidate implements Serializable {

    private static final long serialVersionUID = 1L;

    @IDMust(message = "id参数必传且需大于0")
    @ApiModelProperty(value = "")
    private Long id;

    @NotNull(message = "temp参数缺失")
    @ApiModelProperty(value = "温度（单位：摄氏度）")
    private BigDecimal temp;

    @NotNull(message = "rh参数缺失")
    @ApiModelProperty(value = "相对湿度（百分比）")
    private BigDecimal rh;

    @NotNull(message = "recordTime参数缺失")
    @ApiModelProperty(value = "记录时间")
    private Date recordTime;

}
