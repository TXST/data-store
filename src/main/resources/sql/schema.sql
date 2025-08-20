# -- 创建数据库
# CREATE DATABASE IF NOT EXISTS sensor_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
#
# -- 使用数据库
# USE sensor_db;
#
# -- 创建传感器数据表
# CREATE TABLE IF NOT EXISTS sensor_data (
#     id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
#     device_id VARCHAR(50) NOT NULL COMMENT '设备ID',
#     device_type VARCHAR(50) NOT NULL COMMENT '设备类型',
#     value DECIMAL(10, 2) NOT NULL COMMENT '传感器值',
#     timestamp BIGINT NOT NULL COMMENT '时间戳',
#     create_time DATETIME NOT NULL COMMENT '入库时间',
#     PRIMARY KEY (id),
#     INDEX idx_device_id (device_id),
#     INDEX idx_timestamp (timestamp)
# ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='传感器数据表';


-- 创建数据库（金仓中数据库称为"数据库"，需提前创建）
CREATE DATABASE IF NOT EXISTS sensor_db WITH ENCODING 'UTF8';

-- 切换数据库
# \c sensor_db;

-- 创建传感器数据表
CREATE TABLE IF NOT EXISTS sensor_data (
                                           id BIGSERIAL NOT NULL PRIMARY KEY, -- 金仓自增主键用BIGSERIAL（对应MySQL的BIGINT AUTO_INCREMENT）
                                           device_id VARCHAR(50) NOT NULL COMMENT '设备ID',
                                           device_type VARCHAR(50) NOT NULL COMMENT '设备类型',
                                           value DECIMAL(10, 2) NOT NULL COMMENT '传感器值',
                                           timestamp BIGINT NOT NULL COMMENT '时间戳',
                                           create_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '入库时间', -- 金仓时间函数为CURRENT_TIMESTAMP
                                           CONSTRAINT idx_device_id UNIQUE (device_id),
                                           CONSTRAINT idx_timestamp UNIQUE (timestamp)
);