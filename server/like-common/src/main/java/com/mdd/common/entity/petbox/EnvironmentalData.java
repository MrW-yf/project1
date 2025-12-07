package com.mdd.common.entity.petbox;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.util.Date;

@Data
@ApiModel("环境监测数据实体")
public class EnvironmentalData implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value="id", type= IdType.AUTO)
    @ApiModelProperty(value = "")
    private Long id;

    @ApiModelProperty(value = "温度（单位：摄氏度）")
    private BigDecimal temp;

    @ApiModelProperty(value = "相对湿度（百分比）")
    private BigDecimal rh;

    @ApiModelProperty(value = "宠物状态")
    private String petStatus;

    @ApiModelProperty(value = "记录时间")
    private Date recordTime;



}