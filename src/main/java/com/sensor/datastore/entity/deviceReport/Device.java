package com.sensor.datastore.entity.deviceReport;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 设备表实体类
 */
@Data
@TableName("device")
public class Device {
    /**
     * 主键
     */
    @TableId(type = IdType.AUTO, value = "device_id")
    private Integer deviceId;

    /**
     * 名称
     */
    @TableField("name")
    private String name;

    /**
     * 类型
     */
    @TableField("type")
    private String type;

    /**
     * 位置
     */
    @TableField("location")
    private String location;

    /**
     * 制造商
     */
    @TableField("manufacturer")
    private String manufacturer;

    /**
     * 安装日期
     */
    @TableField("installation_date")
    private String installationDate;
}