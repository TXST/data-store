package com.sensor.datastore.entity.soil;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 污染物标准表实体类
 */
@Data
@TableName("pollutant_standard")
public class PollutantStandard {
    /**
     * 主键
     */
    @TableId(type = IdType.AUTO, value = "StandardID")
    private Integer standardId;

    /**
     * 污染物类型（外键）
     */
    @TableField("PollutantType")
    private String pollutantType;

    /**
     * 安全限值
     */
    @TableField("SafeLimit")
    private String safeLimit;

    /**
     * 危害等级
     */
    @TableField("HazardLevel")
    private String hazardLevel;

    /**
     * 备注信息
     */
    @TableField("Remarks")
    private String remarks;
}