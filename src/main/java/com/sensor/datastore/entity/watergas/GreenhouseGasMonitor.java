package com.sensor.datastore.entity.watergas;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 温室气体监测表实体类
 */
@Data
@TableName("greenhouse_gas_monitor")
public class GreenhouseGasMonitor {
    /**
     * 唯一标识符
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 物联网设备ID（外键）
     */
    @TableField("device_id")
    private String deviceId;

    /**
     * 监测时间
     */
    @TableField("monitoring_time")
    private String monitoringTime;

    /**
     * 二氧化碳（CO2）浓度
     */
    @TableField("co2_concentration")
    private Double co2Concentration;

    /**
     * 甲烷（CH4）浓度
     */
    @TableField("methane_concentration")
    private Double methaneConcentration;

    /**
     * 氧化亚氮（N2O）浓度
     */
    @TableField("nitrous_oxide_concentration")
    private Double nitrousOxideConcentration;

    /**
     * 监测点的地理位置
     */
    @TableField("location")
    private Double location;

    /**
     * 监测点的温度
     */
    @TableField("temperature")
    private Double temperature;

    /**
     * 监测点的湿度
     */
    @TableField("humidity")
    private Double humidity;

    /**
     * 大气压力
     */
    @TableField("atmospheric_pressure")
    private Double atmosphericPressure;

    /**
     * 风速
     */
    @TableField("wind_speed")
    private Double windSpeed;

    /**
     * 设备状态
     */
    @TableField("status")
    private String status;

    /**
     * 备注信息
     */
    @TableField("remarks")
    private String remarks;
}