package com.sensor.datastore.entity.deviceReport;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 报表数据表实体类
 */
@Data
@TableName("report_data")
public class ReportData {
    /**
     * 主键
     */
    @TableId(type = IdType.AUTO, value = "reportID")
    private Integer reportId;

    /**
     * 报表模版id，外键
     */
    @TableField("templateID")
    private String templateId;

    /**
     * 生成日期
     */
    @TableField("generatedDate")
    private String generatedDate;

    /**
     * 存储报表的JSON、CSV或XML格式数据
     */
    @TableField("reportData")
    private String reportData;
}