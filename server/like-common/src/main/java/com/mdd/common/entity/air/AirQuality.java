package com.mdd.common.entity.air;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.Date;

@Data
@EqualsAndHashCode(callSuper =false)
@Accessors(chain = true)
@TableName("air_quality")
public class AirQuality {
    private Long id;
    private String deviceId;
    private String location;
    private Double pm25;
    private Double pm10;
    private Double co2;
    private Double temperature;
    private Double humidity;
    private Integer virusRiskLevel;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
}
