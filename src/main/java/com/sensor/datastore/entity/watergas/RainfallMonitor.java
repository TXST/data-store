package com.sensor.datastore.entity.watergas;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 降雨量监测表实体类
 */
@Data
@TableName("rainfall_monitor")
public class RainfallMonitor {
    /**
     * 降雨量id
     */
    @TableId(type = IdType.AUTO, value = "rainfall_id")
    private Integer rainfallId;

    /**
     * 降雨量
     */
    @TableField("rainfall")
    private Double rainfall;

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