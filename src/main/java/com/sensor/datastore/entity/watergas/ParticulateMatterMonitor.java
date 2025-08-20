package com.sensor.datastore.entity.watergas;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 颗粒物监测表实体类
 */
@Data
@TableName("particulate_matter_monitor")
public class ParticulateMatterMonitor {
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
     * PM2.5颗粒物浓度
     */
    @TableField("pm2_5_concentration")
    private Double pm25Concentration;

    /**
     * PM10颗粒物浓度
     */
    @TableField("pm10_concentration")
    private Double pm10Concentration;

    /**
     * 总颗粒物浓度
     */
    @TableField("total_particulate_matter")
    private Double totalParticulateMatter;

    /**
     * 监测点的地理位置
     */
    @TableField("location")
    private Double location;

    /**
     * 环境条件描述
     */
    @TableField("environmental_conditions")
    private Double environmentalConditions;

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