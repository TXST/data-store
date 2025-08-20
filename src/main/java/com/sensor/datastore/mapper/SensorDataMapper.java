package com.sensor.datastore.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sensor.datastore.entity.SensorData;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * SensorData的Mapper接口
 */
public interface SensorDataMapper extends BaseMapper<SensorData> {
    
    /**
     * 批量插入传感器数据
     * @param sensorDataList 传感器数据列表
     * @return 插入成功的记录数
     */
    int batchInsert(@Param("list") List<SensorData> sensorDataList);
}
