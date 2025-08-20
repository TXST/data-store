package com.sensor.datastore.entity.deviceReport;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 报警记录表实体类
 */
@Data
@TableName("alert_record")
public class AlertRecord {
    /**
     * 主键
     */
    @TableId(type = IdType.AUTO, value = "alert_id")
    private Integer alertId;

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
     * 预警类型
     */
    @TableField("alert_type")
    private String alertType;

    /**
     * 预警状态
     */
    @TableField("status")
    private String status;
}