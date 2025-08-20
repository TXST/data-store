package com.sensor.datastore.entity.watergas;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 煤矸石监测表实体类
 */
@Data
@TableName("gangue_monitor")
public class GangueMonitor {
    /**
     * 唯一标识符
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 煤矸石来源
     */
    @TableField("gangue_source")
    private String gangueSource;

    /**
     * 生产日期
     */
    @TableField("production_date")
    private String productionDate;

    /**
     * 数量
     */
    @TableField("quantity")
    private Double quantity;

    /**
     * 存储地点
     */
    @TableField("storage_location")
    private String storageLocation;

    /**
     * 处理方式
     */
    @TableField("disposal_method")
    private String disposalMethod;

    /**
     * 利用详情
     */
    @TableField("utilization_details")
    private String utilizationDetails;

    /**
     * 环境影响评估
     */
    @TableField("environmental_impact")
    private String environmentalImpact;

    /**
     * 监测状态
     */
    @TableField("monitoring_status")
    private String monitoringStatus;

    /**
     * 最后一次检查日期
     */
    @TableField("last_inspected_date")
    private String lastInspectedDate;

    /**
     * 备注信息
     */
    @TableField("remarks")
    private String remarks;
}