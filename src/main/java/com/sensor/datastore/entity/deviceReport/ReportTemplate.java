package com.sensor.datastore.entity.deviceReport;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 报表模版表实体类
 */
@Data
@TableName("report_template")
public class ReportTemplate {
    /**
     * 主键
     */
    @TableId(type = IdType.AUTO, value = "templateID")
    private Integer templateId;

    /**
     * 报表名
     */
    @TableField("templateName")
    private String templateName;

    /**
     * 查询语句
     */
    @TableField("sqlQuery")
    private String sqlQuery;

    /**
     * 创建人
     */
    @TableField("createdBy")
    private String createdBy;

    /**
     * 创建日期
     */
    @TableField("creationDate")
    private String creationDate;
}