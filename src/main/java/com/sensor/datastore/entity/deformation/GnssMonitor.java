package com.sensor.datastore.entity.deformation;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * GNSS监测表实体类
 */
@Data
@TableName("gnss_monitor")
public class GnssMonitor {
    /**
     * 主键
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * GNSS监测站的唯一标识符（外键）
     */
    @TableField("StationID")
    private Integer stationId;

    /**
     * 数据记录的时间戳
     */
    @TableField("Timestamp")
    private String timestamp;

    /**
     * 监测点纬度
     */
    @TableField("Latitude")
    private String latitude;

    /**
     * 监测点经度
     */
    @TableField("Longitude")
    private String longitude;

    /**
     * 监测点海拔
     */
    @TableField("Altitude")
    private Double altitude;

    /**
     * 东向位移
     */
    @TableField("Easting")
    private Double easting;

    /**
     * 北向位移
     */
    @TableField("Northing")
    private Double northing;

    /**
     * 垂直位移
     */
    @TableField("Vertical")
    private Double vertical;

    /**
     * 东向速度
     */
    @TableField("VelocityEast")
    private Double velocityEast;

    /**
     * 北向速度
     */
    @TableField("VelocityNorth")
    private Double velocityNorth;

    /**
     * 垂直速度
     */
    @TableField("VelocityVertical")
    private Double velocityVertical;

    /**
     * 备注信息
     */
    @TableField("Remarks")
    private String remarks;
}