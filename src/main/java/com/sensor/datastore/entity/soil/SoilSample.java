package com.sensor.datastore.entity.soil;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 土壤样本表实体类
 */
@Data
@TableName("soil_sample")
public class SoilSample {
    /**
     * 主键
     */
    @TableId(type = IdType.AUTO, value = "SampleID")
    private Integer sampleId;

    /**
     * 外键，对应监测站点表
     */
    @TableField("SiteID")
    private Integer siteId;

    /**
     * 采样日期
     */
    @TableField("CollectionDate")
    private String collectionDate;

    /**
     * 采样人
     */
    @TableField("Collector")
    private String collector;

    /**
     * 备注信息
     */
    @TableField("Remarks")
    private String remarks;
}