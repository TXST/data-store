-- 水气声渣物联网监测数据库

-- 地下水监测表
CREATE TABLE IF NOT EXISTS groundwater_monitor (
                                                   groundwater_id INT(11) NOT NULL PRIMARY KEY,
    water_level DOUBLE NOT NULL COMMENT '水位',
    turbidity DOUBLE NOT NULL COMMENT '浊度',
    depth DOUBLE NOT NULL COMMENT '埋深',
    conductivity DOUBLE NOT NULL COMMENT '电导率',
    ph_value DOUBLE NOT NULL COMMENT 'PH值',
    temperature DOUBLE NOT NULL COMMENT '温度',
    oxygen_solubility DOUBLE NOT NULL COMMENT '溶氧度',
    time TIME NOT NULL COMMENT '时相',
    model_No VARCHAR(255) NOT NULL COMMENT '机器型号',
    mining_area_id INT(11) NOT NULL COMMENT '矿区id',
    remark VARCHAR(255) COMMENT '备注',
    CONSTRAINT fk_groundwater_mining FOREIGN KEY (mining_area_id) REFERENCES mining_area(id)
    );

-- 降雨量监测表
CREATE TABLE IF NOT EXISTS rainfall_monitor (
                                                rainfall_id INT(11) NOT NULL PRIMARY KEY,
    rainfall DOUBLE NOT NULL COMMENT '降雨量',
    time TIME NOT NULL COMMENT '时相',
    model_No VARCHAR(255) NOT NULL COMMENT '机器型号',
    mining_area_id INT(11) NOT NULL COMMENT '矿区id',
    remark VARCHAR(255) COMMENT '备注',
    CONSTRAINT fk_rainfall_mining FOREIGN KEY (mining_area_id) REFERENCES mining_area(id)
    );

-- 地表水监测表
CREATE TABLE IF NOT EXISTS surface_water_monitor (
                                                     id INT(11) NOT NULL PRIMARY KEY,
    water_level DOUBLE NOT NULL COMMENT '水位',
    flow_velocity DOUBLE NOT NULL COMMENT '流速',
    Instantaneous_flow_rate DOUBLE NOT NULL COMMENT '瞬时流量',
    time TIME NOT NULL COMMENT '时相',
    model_No VARCHAR(255) NOT NULL COMMENT '机器型号',
    mining_area_id INT(11) NOT NULL COMMENT '矿区id',
    remark VARCHAR(255) COMMENT '备注',
    CONSTRAINT fk_surface_mining FOREIGN KEY (mining_area_id) REFERENCES mining_area(id)
    );

-- 烟气监测表
CREATE TABLE IF NOT EXISTS flue_gas_monitor (
                                                id INT(11) NOT NULL PRIMARY KEY,
    device_id VARCHAR(255) NOT NULL COMMENT '物联网设备ID',
    monitoring_time TIME NOT NULL COMMENT '监测时间',
    co_concentration DOUBLE NOT NULL COMMENT '一氧化碳浓度',
    co2_concentration DOUBLE NOT NULL COMMENT '二氧化碳浓度',
    so2_concentration DOUBLE NOT NULL COMMENT '二氧化硫浓度',
    nox_concentration DOUBLE NOT NULL COMMENT '氮氧化物浓度',
    particulate_matter DOUBLE NOT NULL COMMENT '颗粒物浓度',
    temperature DOUBLE NOT NULL COMMENT '烟气温度',
    humidity DOUBLE NOT NULL COMMENT '湿度',
    flow_rate DOUBLE NOT NULL COMMENT '烟气流量',
    location VARCHAR(255) NOT NULL COMMENT '监测点的地理位置',
    status VARCHAR(255) NOT NULL COMMENT '设备状态',
    remarks VARCHAR(255) COMMENT '备注',
    CONSTRAINT fk_flue_device FOREIGN KEY (device_id) REFERENCES device(device_id)
    );

-- 颗粒物监测表
CREATE TABLE IF NOT EXISTS particulate_matter_monitor (
                                                          id INT(11) NOT NULL PRIMARY KEY,
    device_id VARCHAR(255) NOT NULL COMMENT '物联网设备ID',
    monitoring_time TIME NOT NULL COMMENT '监测时间',
    pm2_5_concentration DOUBLE NOT NULL COMMENT 'PM2.5颗粒物浓度',
    pm10_concentration DOUBLE NOT NULL COMMENT 'PM10颗粒物浓度',
    total_particulate_matter DOUBLE NOT NULL COMMENT '总颗粒物浓度',
    location DOUBLE NOT NULL COMMENT '监测点的地理位置',
    environmental_conditions DOUBLE NOT NULL COMMENT '环境条件描述',
    status VARCHAR(255) NOT NULL COMMENT '设备状态',
    remarks VARCHAR(255) COMMENT '备注信息',
    CONSTRAINT fk_particulate_device FOREIGN KEY (device_id) REFERENCES device(device_id)
    );

-- 温室气体监测表
CREATE TABLE IF NOT EXISTS greenhouse_gas_monitor (
                                                      id INT(11) NOT NULL PRIMARY KEY,
    device_id VARCHAR(255) NOT NULL COMMENT '物联网设备ID',
    monitoring_time TIME NOT NULL COMMENT '监测时间',
    co2_concentration DOUBLE NOT NULL COMMENT '二氧化碳（CO2）浓度',
    methane_concentration DOUBLE NOT NULL COMMENT '甲烷（CH4）浓度',
    nitrous_oxide_concentration DOUBLE NOT NULL COMMENT '氧化亚氮（N2O）浓度',
    location DOUBLE NOT NULL COMMENT '监测点的地理位置',
    temperature DOUBLE NOT NULL COMMENT '监测点的温度',
    humidity DOUBLE NOT NULL COMMENT '监测点的湿度',
    atmospheric_pressure DOUBLE NOT NULL COMMENT '大气压力',
    wind_speed DOUBLE NOT NULL COMMENT '风速',
    status VARCHAR(255) NOT NULL COMMENT '设备状态',
    remarks VARCHAR(255) COMMENT '备注信息',
    CONSTRAINT fk_greenhouse_device FOREIGN KEY (device_id) REFERENCES device(device_id)
    );

-- 噪声监测表
CREATE TABLE IF NOT EXISTS noise_monitor (
                                             id INT(11) NOT NULL PRIMARY KEY,
    monitoring_location VARCHAR(255) NOT NULL COMMENT '监测地点',
    monitoring_time TIME NOT NULL COMMENT '监测时间',
    noise_meter_model VARCHAR(255) NOT NULL COMMENT '噪声测量仪器型号',
    noise_level_db DOUBLE NOT NULL COMMENT '噪声水平',
    average_noise_level DOUBLE NOT NULL COMMENT '平均噪声水平',
    noise_source_description DOUBLE NOT NULL COMMENT '噪声源描述',
    environmental_conditions DOUBLE NOT NULL COMMENT '环境条件描述',
    remarks VARCHAR(255) COMMENT '备注信息'
    );

-- 煤矸石监测表
CREATE TABLE IF NOT EXISTS gangue_monitor (
                                              id INT(11) NOT NULL PRIMARY KEY,
    gangue_source VARCHAR(255) NOT NULL COMMENT '煤矸石来源',
    production_date TIME NOT NULL COMMENT '生产日期',
    quantity DOUBLE NOT NULL COMMENT '数量',
    storage_location VARCHAR(255) NOT NULL COMMENT '存储地点',
    disposal_method VARCHAR(255) NOT NULL COMMENT '处理方式',
    utilization_details VARCHAR(255) NOT NULL COMMENT '利用详情',
    environmental_impact VARCHAR(255) NOT NULL COMMENT '环境影响评估',
    monitoring_status VARCHAR(255) NOT NULL COMMENT '监测状态',
    last_inspected_date TIME NOT NULL COMMENT '最后一次检查日期',
    remarks VARCHAR(255) COMMENT '备注信息'
    );


-- 气象监测数据库

-- 气象站点监测表
CREATE TABLE IF NOT EXISTS meteorological_station (
                                                      id INT(11) NOT NULL PRIMARY KEY,
    stationID INT(11) NOT NULL COMMENT '气象站点的唯一标识',
    deviceID INT(11) NOT NULL COMMENT '物联网设备的唯一标识符',
    timestamp TIME NOT NULL COMMENT '数据记录的时间戳',
    temperature DOUBLE NOT NULL COMMENT '温度',
    humidity DOUBLE NOT NULL COMMENT '湿度',
    windSpeed DOUBLE NOT NULL COMMENT '风速',
    windDirection DOUBLE NOT NULL COMMENT '风向',
    pressure DOUBLE NOT NULL COMMENT '气压',
    precipitation DOUBLE NOT NULL COMMENT '降水量',
    remarks VARCHAR(255) COMMENT '备注信息'
    );


-- 形变监测数据库

-- INSAR形变数据表
CREATE TABLE IF NOT EXISTS insar_deformation (
                                                 INSAR_deformation_id INT(11) NOT NULL PRIMARY KEY,
    time TIME NOT NULL COMMENT '时相',
    deformation_interval VARCHAR(200) NOT NULL COMMENT '形变区间',
    keymonitoringregion DOUBLE NOT NULL COMMENT '重点监测区面积',
    nonkeymonitoringregion DOUBLE NOT NULL COMMENT '非重点监测区面积',
    ecologicalrestorationregion DOUBLE NOT NULL COMMENT '生态修复区面积',
    nonecologicalrestorationregion DOUBLE NOT NULL COMMENT '非生态修复区面积',
    range_id INT(11) NOT NULL COMMENT '区域类型id',
    mining_area_id INT(11) NOT NULL COMMENT '矿区id',
    remark VARCHAR(255) COMMENT '备注',
    CONSTRAINT fk_insar_range FOREIGN KEY (range_id) REFERENCES region_type(id),
    CONSTRAINT fk_insar_mining FOREIGN KEY (mining_area_id) REFERENCES mining_area(id)
    );

-- 边坡雷达监测表
CREATE TABLE IF NOT EXISTS slope_radar_monitor (
                                                   deformation_id INT(11) NOT NULL PRIMARY KEY,
    dip_angle DOUBLE NOT NULL COMMENT '倾角',
    acceleration DOUBLE NOT NULL COMMENT '加速度',
    X_displacement DOUBLE NOT NULL COMMENT 'X位移',
    Y_displacement DOUBLE NOT NULL COMMENT 'Y位移',
    Z_displacement DOUBLE NOT NULL COMMENT 'Z位移',
    time TIME NOT NULL COMMENT '时相',
    model_No VARCHAR(255) NOT NULL COMMENT '机器型号',
    mining_area_id INT(11) NOT NULL COMMENT '矿区id',
    remark VARCHAR(255) COMMENT '备注',
    CONSTRAINT fk_slope_mining FOREIGN KEY (mining_area_id) REFERENCES mining_area(id)
    );

-- GNSS监测表
CREATE TABLE IF NOT EXISTS gnss_monitor (
                                            ID INT(11) NOT NULL PRIMARY KEY,
    StationID INT(11) NOT NULL COMMENT 'GNSS监测站的唯一标识符',
    Timestamp TIME NOT NULL COMMENT '数据记录的时间戳',
    Latitude VARCHAR(255) NOT NULL COMMENT '监测点纬度',
    Longitude VARCHAR(255) NOT NULL COMMENT '监测点经度',
    Altitude DOUBLE NOT NULL COMMENT '监测点海拔',
    Easting DOUBLE NOT NULL COMMENT '东向位移',
    Northing DOUBLE NOT NULL COMMENT '北向位移',
    Vertical DOUBLE NOT NULL COMMENT '垂直位移',
    VelocityEast DOUBLE NOT NULL COMMENT '东向速度',
    VelocityNorth DOUBLE NOT NULL COMMENT '北向速度',
    VelocityVertical DOUBLE NOT NULL COMMENT '垂直速度',
    Remarks VARCHAR(255) COMMENT '备注信息',
    CONSTRAINT fk_gnss_station FOREIGN KEY (StationID) REFERENCES gnss_station(id)
    );

-- 裂缝仪监测表
CREATE TABLE IF NOT EXISTS crack_meter_monitor (
                                                   ID INT NOT NULL PRIMARY KEY,
                                                   InstrumentID VARCHAR(50) NOT NULL COMMENT '裂缝仪器唯一标识符',
    InspectionDate DATETIME NOT NULL COMMENT '时间',
    Location VARCHAR(255) NOT NULL COMMENT '检测位置',
    CrackWidth DECIMAL(6,2) NOT NULL COMMENT '裂缝宽度',
    CrackLength DECIMAL(6,2) NOT NULL COMMENT '裂缝长度',
    CrackDepth DECIMAL(6,2) NOT NULL COMMENT '裂缝深度',
    ImagePath VARCHAR(255) NOT NULL COMMENT '裂缝图片',
    Accuracy DECIMAL(4,2) NOT NULL COMMENT '测量精度',
    BatteryStatus VARCHAR(50) NOT NULL COMMENT '电池状态',
    Remarks TEXT COMMENT '备注信息'
    );


-- 土壤监测数据库

-- 监测站点表
CREATE TABLE IF NOT EXISTS soil_monitor_site (
                                                 SiteID INT(11) NOT NULL PRIMARY KEY,
    SiteName INT(11) NOT NULL COMMENT '站点名',
    Location VARCHAR(255) NOT NULL COMMENT '经纬度',
    Description VARCHAR(255) COMMENT '站点描述'
    );

-- 土壤样本表
CREATE TABLE IF NOT EXISTS soil_sample (
                                           SampleID INT(11) NOT NULL PRIMARY KEY,
    SiteID INT(11) NOT NULL COMMENT '外键，对应监测站点表',
    CollectionDate TIME NOT NULL COMMENT '采样日期',
    Collector VARCHAR(255) NOT NULL COMMENT '采样人',
    Remarks VARCHAR(255) COMMENT '备注信息',
    CONSTRAINT fk_soil_sample_site FOREIGN KEY (SiteID) REFERENCES soil_monitor_site(SiteID)
    );

-- 污染物数据表
CREATE TABLE IF NOT EXISTS pollutant_data (
                                              DataID INT(11) NOT NULL PRIMARY KEY,
    SampleID INT(11) NOT NULL COMMENT '外键，对应土壤样本表',
    Timestamp TIME NOT NULL COMMENT '数据记录的时间戳',
    PollutantType VARCHAR(255) NOT NULL COMMENT '污染物类型',
    Concentration VARCHAR(255) NOT NULL COMMENT '污染物浓度',
    DetectionMethod VARCHAR(255) NOT NULL COMMENT '检测方法',
    Remarks VARCHAR(255) COMMENT '备注信息',
    CONSTRAINT fk_pollutant_sample FOREIGN KEY (SampleID) REFERENCES soil_sample(SampleID)
    );

-- 污染物标准表
CREATE TABLE IF NOT EXISTS pollutant_standard (
                                                  StandardID INT(11) NOT NULL PRIMARY KEY,
    PollutantType VARCHAR(255) NOT NULL COMMENT '污染物类型',
    SafeLimit VARCHAR(255) NOT NULL COMMENT '安全限值',
    HazardLevel VARCHAR(255) NOT NULL COMMENT '危害等级',
    Remarks VARCHAR(255) COMMENT '备注信息',
    CONSTRAINT fk_standard_pollutant FOREIGN KEY (PollutantType) REFERENCES pollutant_type(type_name)
    );


-- 设备信息与项目报表数据库

-- 设备表
CREATE TABLE IF NOT EXISTS device (
                                      device_id INT(11) NOT NULL PRIMARY KEY,
    name VARCHAR(255) NOT NULL COMMENT '名称',
    type VARCHAR(255) NOT NULL COMMENT '类型',
    location VARCHAR(255) NOT NULL COMMENT '位置',
    manufacturer VARCHAR(255) NOT NULL COMMENT '制造商',
    installation_date TIME NOT NULL COMMENT '安装日期'
    );

-- 传感器数据表
CREATE TABLE IF NOT EXISTS sensor_data (
                                           data_id INT(11) NOT NULL PRIMARY KEY,
    device_id INT(11) NOT NULL COMMENT '设备id外键',
    timestamp TIME NOT NULL COMMENT '时间戳',
    sensor_type VARCHAR(255) NOT NULL COMMENT '设备类型',
    reading VARCHAR(255) NOT NULL COMMENT '传感器读数',
    CONSTRAINT fk_sensor_device FOREIGN KEY (device_id) REFERENCES device(device_id)
    );

-- 报警记录表
CREATE TABLE IF NOT EXISTS alert_record (
                                            alert_id INT(11) NOT NULL PRIMARY KEY,
    device_id INT(11) NOT NULL COMMENT '设备id外键',
    timestamp TIME NOT NULL COMMENT '时间戳',
    alert_type VARCHAR(255) NOT NULL COMMENT '预警类型',
    status VARCHAR(255) NOT NULL COMMENT '预警状态',
    CONSTRAINT fk_alert_device FOREIGN KEY (device_id) REFERENCES device(device_id)
    );

-- 日志表
CREATE TABLE IF NOT EXISTS operation_log (
                                             log_id INT(11) NOT NULL PRIMARY KEY,
    user_id INT(11) NOT NULL COMMENT '用户id外键',
    timestamp TIME NOT NULL COMMENT '时间戳',
    eoperation_typ VARCHAR(255) NOT NULL COMMENT '操作类型',
    detail VARCHAR(255) NOT NULL COMMENT '操作详情',
    CONSTRAINT fk_log_user FOREIGN KEY (user_id) REFERENCES sys_user(id)
    );

-- 报表模版表
CREATE TABLE IF NOT EXISTS report_template (
                                               templateID INT(11) NOT NULL PRIMARY KEY,
    templateName VARCHAR(255) NOT NULL COMMENT '报表名',
    sqlQuery VARCHAR(255) NOT NULL COMMENT '查询语句',
    createdBy VARCHAR(255) NOT NULL COMMENT '创建人',
    creationDate TIME NOT NULL COMMENT '创建日期'
    );

-- 报表数据表
CREATE TABLE IF NOT EXISTS report_data (
                                           reportID INT(11) NOT NULL PRIMARY KEY,
    templateID VARCHAR(255) NOT NULL COMMENT '报表模版id，外键',
    generatedDate VARCHAR(255) NOT NULL COMMENT '生成日期',
    reportData TEXT NOT NULL COMMENT '存储报表的JSON、CSV或XML格式数据',
    CONSTRAINT fk_report_template FOREIGN KEY (templateID) REFERENCES report_template(templateID)
    );