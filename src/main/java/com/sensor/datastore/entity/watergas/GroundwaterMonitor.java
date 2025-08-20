package com.sensor.datastore.entity.watergas;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 地下水监测表实体类
 */
@Data
@TableName("groundwater_monitor")
public class GroundwaterMonitor {
    /**
     * 地下水id
     */
    @TableId(type = IdType.AUTO, value = "groundwater_id")
    private Integer groundwaterId;

    /**
     * 水位
     */
    @TableField("water_level")
    private Double waterLevel;

    /**
     * 浊度
     */
    @TableField("turbidity")
    private Double turbidity;

    /**
     * 埋深
     */
    @TableField("depth")
    private Double depth;

    /**
     * 电导率
     */
    @TableField("conductivity")
    private Double conductivity;

    /**
     * PH值
     */
    @TableField("ph_value")
    private Double phValue;

    /**
     * 温度
     */
    @TableField("temperature")
    private Double temperature;

    /**
     * 溶氧度
     */
    @TableField("oxygen_solubility")
    private Double oxygenSolubility;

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