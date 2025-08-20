package com.sensor.datastore.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import lombok.Data;

/**
 * 传感器数据实体类
 */
@Data
@TableName("sensor_data") // 对应数据库表名
public class SensorData {
    
    @TableId(type = IdType.AUTO)  // 主键自增
    private Long id;
    
    @TableField("device_id")  // 对应表中device_id字段
    private String deviceId;
    
    @TableField("device_type")  // 对应表中device_type字段
    private String deviceType;
    
    @TableField("value")  // 对应表中value字段
    private Double value;
    
    @TableField("timestamp")  // 对应表中timestamp字段
    private Long timestamp;
    
    @TableField(value = "create_time", fill = com.baomidou.mybatisplus.annotation.FieldFill.INSERT)  
    private String createTime;  // 入库时间，自动填充
}
