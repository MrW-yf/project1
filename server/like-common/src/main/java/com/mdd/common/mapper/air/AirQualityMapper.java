package com.mdd.common.mapper.air;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mdd.common.entity.air.AirQuality;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.Date;
import java.util.List;

public interface AirQualityMapper extends BaseMapper<AirQuality> {

    @Select("SELECT * FROM air_quality WHERE device_id = #{deviceId} AND create_time >= #{startTime} AND create_time <= #{endTime} ORDER BY create_time DESC")
    List<AirQuality> selectByDeviceAndTimeRange(@Param("deviceId") String deviceId,
                                                @Param("startTime") Date startTime,
                                                @Param("endTime") Date endTime);
}