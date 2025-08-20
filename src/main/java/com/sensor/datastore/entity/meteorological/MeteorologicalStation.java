package com.sensor.datastore.entity.meteorological;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 气象站点监测表实体类
 */
@Data
@TableName("meteorological_station")
public class MeteorologicalStation {
    /**
     * 主键
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 气象站点的唯一标识
     */
    @TableField("stationID")
    private Integer stationId;

    /**
     * 物联网设备的唯一标识符
     */
    @TableField("deviceID")
    private Integer deviceId;

    /**
     * 数据记录的时间戳
     */
    @TableField("timestamp")
    private String timestamp;

    /**
     * 温度
     */
    @TableField("temperature")
    private Double temperature;

    /**
     * 湿度
     */
    @TableField("humidity")
    private Double humidity;

    /**
     * 风速
     */
    @TableField("windSpeed")
    private Double windSpeed;

    /**
     * 风向
     */
    @TableField("windDirection")
    private Double windDirection;

    /**
     * 气压
     */
    @TableField("pressure")
    private Double pressure;

    /**
     * 降水量
     */
    @TableField("precipitation")
    private Double precipitation;

    /**
     * 备注信息
     */
    @TableField("remarks")
    private String remarks;
}