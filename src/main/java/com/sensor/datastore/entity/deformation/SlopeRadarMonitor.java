package com.sensor.datastore.entity.deformation;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 边坡雷达监测表实体类
 */
@Data
@TableName("slope_radar_monitor")
public class SlopeRadarMonitor {
    /**
     * 地灾形变id
     */
    @TableId(type = IdType.AUTO, value = "deformation_id")
    private Integer deformationId;

    /**
     * 倾角
     */
    @TableField("dip_angle")
    private Double dipAngle;

    /**
     * 加速度
     */
    @TableField("acceleration")
    private Double acceleration;

    /**
     * X位移
     */
    @TableField("X_displacement")
    private Double xDisplacement;

    /**
     * Y位移
     */
    @TableField("Y_displacement")
    private Double yDisplacement;

    /**
     * Z位移
     */
    @TableField("Z_displacement")
    private Double zDisplacement;

    /**
     * 时相
     */
    @TableField("time")
    private String time;

    /**
     * 机器型号
     */
    @TableField("model_No")
    private String modelNo;

    /**
     * 矿区id（外键）
     */
    @TableField("mining_area_id")
    private Integer miningAreaId;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}