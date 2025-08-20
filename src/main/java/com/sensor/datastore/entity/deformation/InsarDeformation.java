package com.sensor.datastore.entity.deformation;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * INSAR形变数据表实体类
 */
@Data
@TableName("insar_deformation")
public class InsarDeformation {
    /**
     * insar形变id
     */
    @TableId(type = IdType.AUTO, value = "INSAR_deformation_id")
    private Integer insarDeformationId;

    /**
     * 时相
     */
    @TableField("time")
    private String time;

    /**
     * 形变区间
     */
    @TableField("deformation_interval")
    private String deformationInterval;

    /**
     * 重点监测区面积
     */
    @TableField("keymonitoringregion")
    private Double keyMonitoringRegion;

    /**
     * 非重点监测区面积
     */
    @TableField("nonkeymonitoringregion")
    private Double nonKeyMonitoringRegion;

    /**
     * 生态修复区面积
     */
    @TableField("ecologicalrestorationregion")
    private Double ecologicalRestorationRegion;

    /**
     * 非生态修复区面积
     */
    @TableField("nonecologicalrestorationregion")
    private Double nonEcologicalRestorationRegion;

    /**
     * 区域类型id（外键）
     */
    @TableField("range_id")
    private Integer rangeId;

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