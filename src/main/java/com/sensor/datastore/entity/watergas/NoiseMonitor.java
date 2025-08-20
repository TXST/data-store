package com.sensor.datastore.entity.watergas;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 噪声监测表实体类
 */
@Data
@TableName("noise_monitor")
public class NoiseMonitor {
    /**
     * 唯一标识符，主键
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 监测地点
     */
    @TableField("monitoring_location")
    private String monitoringLocation;

    /**
     * 监测时间
     */
    @TableField("monitoring_time")
    private String monitoringTime;

    /**
     * 噪声测量仪器型号
     */
    @TableField("noise_meter_model")
    private String noiseMeterModel;

    /**
     * 噪声水平
     */
    @TableField("noise_level_db")
    private Double noiseLevelDb;

    /**
     * 平均噪声水平
     */
    @TableField("average_noise_level")
    private Double averageNoiseLevel;

    /**
     * 噪声源描述
     */
    @TableField("noise_source_description")
    private Double noiseSourceDescription;

    /**
     * 环境条件描述
     */
    @TableField("environmental_conditions")
    private Double environmentalConditions;

    /**
     * 备注信息
     */
    @TableField("remarks")
    private String remarks;
}