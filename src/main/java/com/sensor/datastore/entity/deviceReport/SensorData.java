package com.sensor.datastore.entity.deviceReport;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 传感器数据表实体类
 */
@Data
@TableName("sensor_dataz")
public class SensorData {
    /**
     * 主键
     */
    @TableId(type = IdType.AUTO, value = "data_id")
    private Integer dataId;

    /**
     * 设备id外键
     */
    @TableField("device_id")
    private Integer deviceId;

    /**
     * 时间戳
     */
    @TableField("timestamp")
    private String timestamp;

    /**
     * 设备类型
     */
    @TableField("sensor_type")
    private String sensorType;

    /**
     * 传感器读数
     */
    @TableField("reading")
    private String reading;
}