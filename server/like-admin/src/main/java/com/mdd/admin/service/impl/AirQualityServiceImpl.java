package com.mdd.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mdd.admin.service.AirQualityService;
import com.mdd.common.entity.air.AirAlertRule;
import com.mdd.common.entity.air.AirQuality;
import com.mdd.common.mapper.air.AirQualityMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

@Slf4j
@Service
public class AirQualityServiceImpl extends ServiceImpl<AirQualityMapper, AirQuality> implements AirQualityService {

    @Override
    public List<AirQuality> getLatestData(String location) {
        LambdaQueryWrapper<AirQuality> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(AirQuality::getLocation, location)
                .orderByDesc(AirQuality::getCreateTime)
                .last("LIMIT 24");
        return this.list(queryWrapper);
    }

    @Override
    public List<AirQuality> getHistoryData(String deviceId, Date startTime, Date endTime) {
        return baseMapper.selectByDeviceAndTimeRange(deviceId, startTime, endTime);
    }

    @Override
    public boolean checkAlertRules(AirQuality airQuality) {
        List<AirAlertRule> rules = getActiveAlertRules();
        for (AirAlertRule rule : rules) {
            if (airQuality.getPm25() > rule.getPm25Threshold() ||
                    airQuality.getPm10() > rule.getPm10Threshold() ||
                    airQuality.getCo2() > rule.getCo2Threshold()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public List<AirAlertRule> getActiveAlertRules() {
        // 这里简化实现，实际应从数据库查询
        AirAlertRule rule1 = new AirAlertRule();
        rule1.setPm25Threshold(75.0);
        rule1.setPm10Threshold(150.0);
        rule1.setCo2Threshold(1000.0);

        return Arrays.asList(rule1)	;
    }
}