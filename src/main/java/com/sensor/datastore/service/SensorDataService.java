package com.sensor.datastore.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sensor.datastore.entity.SensorDataZTB;
import java.util.List;

public interface SensorDataService extends IService<SensorDataZTB> {
    /**
     * 批量插入传感器数据
     * @param sensorDataZTBList 传感器数据列表
     * @return 是否插入成功
     */
    boolean batchInsertData(List<SensorDataZTB> sensorDataZTBList);

    /**
     * 使用MyBatis-Plus自带的批量插入方法
     * @param sensorDataZTBList 传感器数据列表
     * @return 是否插入成功
     */
    boolean saveBatchData(List<SensorDataZTB> sensorDataZTBList);
    
    /**
     * 单条插入数据
     */
    boolean insertSingleData(SensorDataZTB sensorDataZTB);
}
    