package com.sensor.datastore.entity.deviceReport;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 日志表实体类
 */
@Data
@TableName("operation_log")
public class OperationLog {
    /**
     * 主键
     */
    @TableId(type = IdType.AUTO, value = "log_id")
    private Integer logId;

    /**
     * 用户id外键
     */
    @TableField("user_id")
    private Integer userId;

    /**
     * 时间戳
     */
    @TableField("timestamp")
    private String timestamp;

    /**
     * 操作类型
     */
    @TableField("eoperation_typ")
    private String eoperationTyp;

    /**
     * 操作详情
     */
    @TableField("detail")
    private String detail;
}