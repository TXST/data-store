package com.sensor.datastore.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sensor.datastore.entity.SensorDataZTB;
import com.sensor.datastore.mapper.SensorDataZTBMapper;
import com.sensor.datastore.service.SensorDataService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SensorDataServiceImpl extends ServiceImpl<SensorDataZTBMapper, SensorDataZTB> implements SensorDataService {

    /**
     * 批量插入传感器数据（使用自定义的批量插入方法）
     * @param sensorDataZTBList 传感器数据列表
     * @return 是否插入成功
     */
    @Override
    public boolean batchInsertData(List<SensorDataZTB> sensorDataZTBList) {
        if (sensorDataZTBList == null || sensorDataZTBList.isEmpty()) {
            return false;
        }
        // 调用自定义的批量插入方法
        int rows = baseMapper.batchInsert(sensorDataZTBList);
        return rows == sensorDataZTBList.size();
    }

    /**
     * 使用MyBatis-Plus自带的批量插入方法
     * @param sensorDataZTBList 传感器数据列表
     * @return 是否插入成功
     */
    @Override
    public boolean saveBatchData(List<SensorDataZTB> sensorDataZTBList) {
        if (sensorDataZTBList == null || sensorDataZTBList.isEmpty()) {
            return false;
        }
        // 使用MyBatis-Plus提供的批量插入方法，默认批次大小是1000
        return saveBatch(sensorDataZTBList);
    }
    
    @Override
    public boolean insertSingleData(SensorDataZTB sensorDataZTB) {
        // 调用单条插入方法
        return save(sensorDataZTB);
    }
}
    