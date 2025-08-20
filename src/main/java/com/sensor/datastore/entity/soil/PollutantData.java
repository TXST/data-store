package com.sensor.datastore.entity.soil;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 污染物数据表实体类
 */
@Data
@TableName("pollutant_data")
public class PollutantData {
    /**
     * 主键
     */
    @TableId(type = IdType.AUTO, value = "DataID")
    private Integer dataId;

    /**
     * 外键，对应土壤样本表
     */
    @TableField("SampleID")
    private Integer sampleId;

    /**
     * 数据记录的时间戳
     */
    @TableField("Timestamp")
    private String timestamp;

    /**
     * 污染物类型
     */
    @TableField("PollutantType")
    private String pollutantType;

    /**
     * 污染物浓度
     */
    @TableField("Concentration")
    private String concentration;

    /**
     * 检测方法
     */
    @TableField("DetectionMethod")
    private String detectionMethod;

    /**
     * 备注信息
     */
    @TableField("Remarks")
    private String remarks;
}