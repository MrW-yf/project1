package com.mdd.admin.validate;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.io.Serializable;
import javax.validation.constraints.*;

@Data
@ApiModel("元器件单位创建参数")
public class ComponentArchivesCreateValidate implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotNull(message = "序号参数缺失")
    @ApiModelProperty(value = "序号")
    private String 序号;

    @NotNull(message = "编码参数缺失")
    @ApiModelProperty(value = "编码")
    private String 编码;

}
