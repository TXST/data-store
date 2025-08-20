package com.sensor.datastore.entity.soil;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 监测站点表实体类
 */
@Data
@TableName("soil_monitor_site")
public class SoilMonitorSite {
    /**
     * 主键
     */
    @TableId(type = IdType.AUTO, value = "SiteID")
    private Integer siteId;

    /**
     * 站点名
     */
    @TableField("SiteName")
    private Integer siteName;

    /**
     * 经纬度
     */
    @TableField("Location")
    private String location;

    /**
     * 站点描述
     */
    @TableField("Description")
    private String description;
}