package com.sensor.datastore.entity.watergas;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 地表水监测表实体类
 */
@Data
@TableName("surface_water_monitor")
public class SurfaceWaterMonitor {
    /**
     * 地表水id
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 水位
     */
    @TableField("water_level")
    private Double waterLevel;

    /**
     * 流速
     */
    @TableField("flow_velocity")
    private Double flowVelocity;

    /**
     * 瞬时流量
     */
    @TableField("Instantaneous_flow_rate")
    private Double instantaneousFlowRate;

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