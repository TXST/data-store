package com.sensor.datastore.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sensor.datastore.entity.SensorData;
import java.util.List;

public interface SensorDataService extends IService<SensorData> {
    /**
     * 批量插入传感器数据
     * @param sensorDataList 传感器数据列表
     * @return 是否插入成功
     */
    boolean batchInsertData(List<SensorData> sensorDataList);

    /**
     * 使用MyBatis-Plus自带的批量插入方法
     * @param sensorDataList 传感器数据列表
     * @return 是否插入成功
     */
    boolean saveBatchData(List<SensorData> sensorDataList);
    
    /**
     * 单条插入数据
     */
    boolean insertSingleData(SensorData sensorData);
}
    