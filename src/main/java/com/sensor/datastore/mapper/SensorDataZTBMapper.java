package com.sensor.datastore.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sensor.datastore.entity.SensorDataZTB;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * SensorData的Mapper接口
 */
public interface SensorDataZTBMapper extends BaseMapper<SensorDataZTB> {
    
    /**
     * 批量插入传感器数据
     * @param sensorDataZTBList 传感器数据列表
     * @return 插入成功的记录数
     */
    int batchInsert(@Param("list") List<SensorDataZTB> sensorDataZTBList);
}
