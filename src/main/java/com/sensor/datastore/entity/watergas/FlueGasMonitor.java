package com.sensor.datastore.entity.watergas;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 烟气监测表实体类
 */
@Data
@TableName("flue_gas_monitor")
public class FlueGasMonitor {
    /**
     * 唯一标识符，主键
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
     * 一氧化碳浓度
     */
    @TableField("co_concentration")
    private Double coConcentration;

    /**
     * 二氧化碳浓度
     */
    @TableField("co2_concentration")
    private Double co2Concentration;

    /**
     * 二氧化硫浓度
     */
    @TableField("so2_concentration")
    private Double so2Concentration;

    /**
     * 氮氧化物浓度
     */
    @TableField("nox_concentration")
    private Double noxConcentration;

    /**
     * 颗粒物浓度
     */
    @TableField("particulate_matter")
    private Double particulateMatter;

    /**
     * 烟气温度
     */
    @TableField("temperature")
    private Double temperature;

    /**
     * 湿度
     */
    @TableField("humidity")
    private Double humidity;

    /**
     * 烟气流量
     */
    @TableField("flow_rate")
    private Double flowRate;

    /**
     * 监测点的地理位置
     */
    @TableField("location")
    private String location;

    /**
     * 设备状态
     */
    @TableField("status")
    private String status;

    /**
     * 备注
     */
    @TableField("remarks")
    private String remarks;
}