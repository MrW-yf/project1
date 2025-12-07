package com.mdd.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mdd.common.entity.air.AirAlertRule;
import com.mdd.common.entity.air.AirQuality;

import java.util.Date;
import java.util.List;

public interface AirQualityService extends IService<AirQuality> {

    List<AirQuality> getLatestData(String location);

    List<AirQuality> getHistoryData(String deviceId, Date startTime, Date endTime);

    boolean checkAlertRules(AirQuality airQuality);

    List<AirAlertRule> getActiveAlertRules();
}