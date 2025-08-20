package com.sensor.datastore.entity.deformation;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 裂缝仪监测表实体类
 */
@Data
@TableName("crack_meter_monitor")
public class CrackMeterMonitor {
    /**
     * 唯一标识符
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 裂缝仪器唯一标识符
     */
    @TableField("InstrumentID")
    private String instrumentId;

    /**
     * 时间
     */
    @TableField("InspectionDate")
    private String inspectionDate;

    /**
     * 检测位置
     */
    @TableField("Location")
    private String location;

    /**
     * 裂缝宽度
     */
    @TableField("CrackWidth")
    private Double crackWidth;

    /**
     * 裂缝长度
     */
    @TableField("CrackLength")
    private Double crackLength;

    /**
     * 裂缝深度
     */
    @TableField("CrackDepth")
    private Double crackDepth;

    /**
     * 裂缝图片
     */
    @TableField("ImagePath")
    private String imagePath;

    /**
     * 测量精度
     */
    @TableField("Accuracy")
    private Double accuracy;

    /**
     * 电池状态
     */
    @TableField("BatteryStatus")
    private String batteryStatus;

    /**
     * 备注信息
     */
    @TableField("Remarks")
    private String remarks;
}