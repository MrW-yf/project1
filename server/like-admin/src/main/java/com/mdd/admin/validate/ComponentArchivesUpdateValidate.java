package com.mdd.admin.validate;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.io.Serializable;
import javax.validation.constraints.*;
import com.mdd.common.validator.annotation.IDMust;

/**
 * 元器件单位参数
 * @author LikeAdmin
 */
@Data
@ApiModel("元器件单位更新参数")
public class ComponentArchivesUpdateValidate implements Serializable {

    private static final long serialVersionUID = 1L;

    @IDMust(message = "序号参数必传且需大于0")
    @ApiModelProperty(value = "序号")
    private String 序号;

    @NotNull(message = "编码参数缺失")
    @ApiModelProperty(value = "编码")
    private String 编码;

}
