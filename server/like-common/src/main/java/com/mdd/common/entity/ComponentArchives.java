package com.mdd.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
@ApiModel("元器件单位实体")
public class ComponentArchives implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value="序号", type= IdType.AUTO)
    @ApiModelProperty(value = "序号")
    private String 序号;

    @ApiModelProperty(value = "编码")
    private String 编码;

}